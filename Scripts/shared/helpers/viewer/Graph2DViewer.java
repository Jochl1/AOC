package helpers.viewer;

import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.net.URI;

import jochli.geometry.Vector2Int;

public class Graph2DViewer
{
    private static final String TEMP_DIR = "Scripts/shared/helpers/viewer/graph2d_temp";

    static
    {
        cleanupOldTempFiles();
    }

    private static void cleanupOldTempFiles()
    {
        try
        {
            File tempDir = new File(TEMP_DIR);
            if (tempDir.exists() && tempDir.isDirectory())
            {
                File[] files = tempDir.listFiles();
                if (files != null)
                {
                    for (File file : files)
                    {
                        if (file.isFile() && file.getName().startsWith("polygon_viewer_"))
                        {
                            file.delete();
                        }
                    }
                }
            }
        } catch (Exception e)
        {
            // ignore
        }
    }

    public static void show(Vector2Int[] points)
    {
        try
        {
            File tempDir = new File(TEMP_DIR);
            if (!tempDir.exists())
                tempDir.mkdirs();

            String htmlPath = TEMP_DIR + "\\polygon_viewer_" + System.currentTimeMillis() + ".html";
            File htmlFile = new File(htmlPath);
            if (htmlFile.exists())
                htmlFile.delete();

            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>\n");
            html.append(
                    "<html>\n<head>\n    <meta charset=\"utf-8\">\n    <title>Polygon Viewer</title>\n    <style>html,body{height:100%;margin:0}canvas{display:block;width:100%;height:100%}</style>\n</head>\n<body>\n<canvas id=\"c\"></canvas>\n<script>\n");

            // Embed points
            html.append("const nodes = [");
            for (int i = 0; i < points.length; i++)
            {
                if (i > 0)
                    html.append(",");
                html.append(String.format("{x:%d,y:%d}", points[i].x, points[i].y));
            }
            html.append("];\n");

            // JS for drawing with pan/zoom
            html.append("const canvas = document.getElementById('c');\n");
            html.append("const ctx = canvas.getContext('2d');\n");
            html.append("// tooltip element appended to body so it floats above canvas\n");
            html.append(
                    "const tooltip = (function(){ const d=document.createElement('div'); d.style.position='fixed'; d.style.pointerEvents='none'; d.style.background='#111'; d.style.color='#fff'; d.style.padding='4px 6px'; d.style.borderRadius='4px'; d.style.fontFamily='monospace'; d.style.fontSize='12px'; d.style.display='none'; d.style.zIndex='9999'; document.body.appendChild(d); return d; })();\n");
            html.append("let scale = 1; let offsetX = 0; let offsetY = 0; let dragging=false; let lastX=0; let lastY=0; let hoverIndex = -1;\n");
            html.append("function fit() {\n");
            html.append("  if(nodes.length===0) return;\n");
            html.append("  let minX=Infinity,maxX=-Infinity,minY=Infinity,maxY=-Infinity;\n");
            html.append("  nodes.forEach(p=>{minX=Math.min(minX,p.x);maxX=Math.max(maxX,p.x);minY=Math.min(minY,p.y);maxY=Math.max(maxY,p.y)});\n");
            html.append("  const w=canvas.width, h=canvas.height; const padding=40; const dataW=maxX-minX||1; const dataH=maxY-minY||1;\n");
            html.append("  const s = Math.min((w-2*padding)/dataW, (h-2*padding)/dataH); scale = s;\n");
            html.append("  offsetX = w/2 - (minX+maxX)/2*scale; offsetY = h/2 - (minY+maxY)/2*scale;\n");
            html.append("}\n");

            html.append("function resize(){ canvas.width=window.innerWidth; canvas.height=window.innerHeight; fit(); draw(); }\n");

            html.append("function toScreen(p){ return {x: p.x*scale+offsetX, y: p.y*scale+offsetY}; }\n");

            html.append(
                    "function draw(){ ctx.clearRect(0,0,canvas.width,canvas.height); if(nodes.length===0) return; ctx.lineWidth=2; ctx.strokeStyle='#00aaff'; ctx.fillStyle='rgba(0,170,255,0.12)';\n");
            html.append("  // draw polygon path\n");
            html.append(
                    "  ctx.beginPath(); const first = toScreen(nodes[0]); ctx.moveTo(first.x, first.y); for(let i=1;i<nodes.length;i++){ const s=toScreen(nodes[i]); ctx.lineTo(s.x,s.y);} ctx.closePath(); ctx.fill(); ctx.stroke();\n");
            html.append("  // draw vertices\n");
            html.append("  ctx.fillStyle='#ffcc00'; for(let i=0;i<nodes.length;i++){ const s=toScreen(nodes[i]); ctx.beginPath(); ctx.arc(s.x,s.y,4,0,Math.PI*2); ctx.fill(); }\n");
            html.append("  // highlight hovered vertex\n");
            html.append("  if(hoverIndex>=0){ const s=toScreen(nodes[hoverIndex]); ctx.beginPath(); ctx.fillStyle='rgba(255,0,0,0.9)'; ctx.arc(s.x,s.y,7,0,Math.PI*2); ctx.fill(); }\n");
            html.append("}\n");

            html.append("canvas.addEventListener('wheel', e=>{ e.preventDefault(); const delta = e.deltaY>0?0.9:1.1; // zoom toward mouse\n");
            html.append(
                    "  const mx = e.clientX, my = e.clientY; const wx = (mx - offsetX)/scale; const wy = (my - offsetY)/scale; scale *= delta; offsetX = mx - wx*scale; offsetY = my - wy*scale; draw(); }, {passive:false});\n");

            html.append("canvas.addEventListener('mousedown', e=>{ dragging=true; lastX=e.clientX; lastY=e.clientY; });\n");
            html.append(
                    "canvas.addEventListener('mousemove', e=>{ const mx = e.clientX, my = e.clientY; const rect = canvas.getBoundingClientRect(); const cx = mx - rect.left; const cy = my - rect.top; if(dragging){ const dx = mx - lastX; const dy = my - lastY; lastX = mx; lastY = my; offsetX += dx; offsetY += dy; draw(); } else { // hover detection\n");
            html.append(
                    "    let found = -1; for(let i=0;i<nodes.length;i++){ const s = toScreen(nodes[i]); const dx = s.x - cx; const dy = s.y - cy; if(dx*dx + dy*dy <= 8*8){ found = i; break; } }\n");
            html.append("    if(found !== hoverIndex){ hoverIndex = found; draw(); }\n");
            html.append(
                    "    if(found >= 0){ tooltip.style.left = (mx + 10) + 'px'; tooltip.style.top = (my + 10) + 'px'; tooltip.textContent = '(' + nodes[found].x + ', ' + nodes[found].y + ')'; tooltip.style.display = 'block'; } else { tooltip.style.display = 'none'; } } });\n");
            html.append("canvas.addEventListener('mouseup', e=>{ dragging=false; });\n");
            html.append("canvas.addEventListener('mouseleave', e=>{ dragging=false; });\n");

            html.append("window.addEventListener('resize', resize);\n");
            html.append("resize();\n");
            html.append("</script>\n</body>\n</html>\n");

            FileWriter fw = new FileWriter(htmlFile);
            fw.write(html.toString());
            fw.close();

            try
            {
                Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
                if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE))
                {
                    URI uri = htmlFile.toURI();
                    desktop.browse(uri);
                }
            } catch (Exception e)
            {
                // ignore opening failure
            }

        } catch (Exception ex)
        {
            System.out.println("Graph2DViewer failed: " + ex.getMessage());
        }
    }
}
