package helpers;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

import jochli.vectors.Vector3Int;

public class Graph3DViewer 
{
    // Overloaded method that accepts only used edges
    public static void show(Vector3Int[] points, ArrayList<Edge> allEdges, ArrayList<Edge> usedEdges)
    {
        show(points, usedEdges);
    }
    
    public static void show(Vector3Int[] points, ArrayList<Edge> edges)
    {
        try
        {
            // Get the root directory (project root)
            String workingDir = System.getProperty("user.dir");
            String htmlPath = workingDir + "\\graph3d_viewer_temp.html";
            
            // Create the HTML with embedded data
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>\n");
            html.append("<html>\n");
            html.append("<head>\n");
            html.append("    <title>Graph 3D</title>\n");
            html.append("    <style>body{margin:0;overflow:hidden;}</style>\n");
            html.append("</head>\n");
            html.append("<body>\n");
            html.append("<script src=\"https://cdn.jsdelivr.net/npm/three@0.128/build/three.min.js\"></script>\n");
            html.append("<script src=\"https://cdn.jsdelivr.net/npm/three@0.128/examples/js/controls/OrbitControls.js\"></script>\n");
            html.append("<script>\n");
            
            // Embed the data directly
            html.append("const nodes = [");
            for (int i = 0; i < points.length; i++)
            {
                if (i > 0) html.append(",");
                html.append(String.format("{id:%d, x:%d, y:%d, z:%d}", i, points[i].x, points[i].y, points[i].z));
            }
            html.append("];\n");

            html.append("const edges = [");
            for (int i = 0; i < edges.size(); i++)
            {
                if (i > 0) html.append(",");
                Edge e = edges.get(i);
                html.append(String.format("{a:%d, b:%d}", e.a, e.b));
            }
            html.append("];\n");
            
            // Add the visualization code
            html.append("function initVisualization() {\n");
            html.append("    console.log('Starting visualization. Nodes: ' + nodes.length + ', Edges: ' + edges.length);\n");
            html.append("    const scene = new THREE.Scene();\n");
            html.append("    scene.background = new THREE.Color(0x1a1a1a);\n");
            html.append("    \n");
            html.append("    const camera = new THREE.PerspectiveCamera(75, window.innerWidth/window.innerHeight, 0.1, 1000000);\n");
            html.append("    camera.frustumCulled = false;\n");
            html.append("\n");
            html.append("    const renderer = new THREE.WebGLRenderer({ antialias: true, logarithmicDepthBuffer: false });\n");
            html.append("    renderer.setSize(window.innerWidth, window.innerHeight);\n");
            html.append("    renderer.setPixelRatio(window.devicePixelRatio);\n");
            html.append("    document.body.appendChild(renderer.domElement);\n");
            html.append("\n");
            html.append("    // Calculate bounds\n");
            html.append("    let minX = Infinity, maxX = -Infinity;\n");
            html.append("    let minY = Infinity, maxY = -Infinity;\n");
            html.append("    let minZ = Infinity, maxZ = -Infinity;\n");
            html.append("    \n");
            html.append("    nodes.forEach(n => {\n");
            html.append("        minX = Math.min(minX, n.x); maxX = Math.max(maxX, n.x);\n");
            html.append("        minY = Math.min(minY, n.y); maxY = Math.max(maxY, n.y);\n");
            html.append("        minZ = Math.min(minZ, n.z); maxZ = Math.max(maxZ, n.z);\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    const centerX = (minX + maxX) / 2;\n");
            html.append("    const centerY = (minY + maxY) / 2;\n");
            html.append("    const centerZ = (minZ + maxZ) / 2;\n");
            html.append("    const sizeX = maxX - minX;\n");
            html.append("    const sizeY = maxY - minY;\n");
            html.append("    const sizeZ = maxZ - minZ;\n");
            html.append("    const maxDim = Math.max(sizeX, sizeY, sizeZ);\n");
            html.append("    const fov = camera.fov * (Math.PI / 180);\n");
            html.append("    let cameraZ = Math.abs(maxDim / 2 / Math.tan(fov / 2));\n");
            html.append("    cameraZ *= 1.5;\n");
            html.append("    \n");
            html.append("    camera.position.set(centerX + cameraZ, centerY + cameraZ, centerZ + cameraZ);\n");
            html.append("    camera.near = Math.max(0.01, maxDim * 0.001);\n");
            html.append("    camera.far = maxDim * 100;\n");
            html.append("    camera.updateProjectionMatrix();\n");
            html.append("    console.log('Scene bounds: X[' + minX + ',' + maxX + '] Y[' + minY + ',' + maxY + '] Z[' + minZ + ',' + maxZ + ']');\n");
            html.append("    console.log('Camera position: ' + camera.position.x + ', ' + camera.position.y + ', ' + camera.position.z);\n");
            html.append("\n");
            html.append("    // Lighting\n");
            html.append("    const ambientLight = new THREE.AmbientLight(0xffffff, 0.7);\n");
            html.append("    scene.add(ambientLight);\n");
            html.append("    ambientLight.frustumCulled = false;\n");
            html.append("    \n");
            html.append("    const directionalLight = new THREE.DirectionalLight(0xffffff, 0.9);\n");
            html.append("    directionalLight.position.set(centerX + cameraZ, centerY + cameraZ, centerZ + cameraZ);\n");
            html.append("    scene.add(directionalLight);\n");
            html.append("    directionalLight.frustumCulled = false;\n");
            html.append("\n");
            html.append("    // Create nodes using InstancedMesh for better performance\n");
            html.append("    const nodeRadius = Math.max(0.5, maxDim * 0.005);\n");
            html.append("    const nodeGeo = new THREE.SphereGeometry(nodeRadius, 8, 8);\n");
            html.append("    const nodeMat = new THREE.MeshPhongMaterial({ color: 0xff5533, emissive: 0xff2200 });\n");
            html.append("    const instancedMesh = new THREE.InstancedMesh(nodeGeo, nodeMat, nodes.length);\n");
            html.append("    instancedMesh.frustumCulled = false;\n");
            html.append("    \n");
            html.append("    const matrix = new THREE.Matrix4();\n");
            html.append("    nodes.forEach((n, idx)=>{\n");
            html.append("        matrix.setPosition(n.x, n.y, n.z);\n");
            html.append("        instancedMesh.setMatrixAt(idx, matrix);\n");
            html.append("    });\n");
            html.append("    instancedMesh.instanceMatrix.needsUpdate = true;\n");
            html.append("    scene.add(instancedMesh);\n");
            html.append("    console.log('Added ' + nodes.length + ' nodes');\n");
            html.append("\n");
            html.append("    // Create all edges as single line segments\n");
            html.append("    const edgePositions = [];\n");
            html.append("    const edgeIndices = [];\n");
            html.append("    edges.forEach((e, idx)=>{\n");
            html.append("        const a = nodes[e.a];\n");
            html.append("        const b = nodes[e.b];\n");
            html.append("        const startIdx = edgePositions.length / 3;\n");
            html.append("        edgePositions.push(a.x, a.y, a.z);\n");
            html.append("        edgePositions.push(b.x, b.y, b.z);\n");
            html.append("        edgeIndices.push(startIdx, startIdx + 1);\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    const edgeGeo = new THREE.BufferGeometry();\n");
            html.append("    edgeGeo.setAttribute('position', new THREE.BufferAttribute(new Float32Array(edgePositions), 3));\n");
            html.append("    edgeGeo.setIndex(new THREE.BufferAttribute(new Uint32Array(edgeIndices), 1));\n");
            html.append("    const edgeMat = new THREE.LineBasicMaterial({ color: 0x4488ff, linewidth: 0.5, transparent: true, opacity: 0.3, fog: false });\n");
            html.append("    const lineSegments = new THREE.LineSegments(edgeGeo, edgeMat);\n");
            html.append("    lineSegments.frustumCulled = false;\n");
            html.append("    scene.add(lineSegments);\n");
            html.append("    console.log('Added ' + edges.length + ' edges');\n");
            html.append("    \n");
            html.append("    // Animation state\n");
            html.append("    let animationState = {\n");
            html.append("        isPlaying: false,\n");
            html.append("        edgesShown: edges.length,\n");
            html.append("        speed: 1,\n");
            html.append("        framesSinceLastEdge: 0\n");
            html.append("    };\n");
            html.append("    \n");
            html.append("    function updateEdgeCount(count) {\n");
            html.append("        animationState.edgesShown = Math.min(count, edges.length);\n");
            html.append("        const maxIndex = animationState.edgesShown * 2;\n");
            html.append("        edgeGeo.setDrawRange(0, maxIndex);\n");
            html.append("        document.getElementById('edgeCountDisplay').textContent = animationState.edgesShown + ' / ' + edges.length;\n");
            html.append("    }\n");
            html.append("\n");
            html.append("    // Create UI controls\n");
            html.append("    const uiDiv = document.createElement('div');\n");
            html.append("    uiDiv.style.position = 'absolute';\n");
            html.append("    uiDiv.style.top = '10px';\n");
            html.append("    uiDiv.style.left = '10px';\n");
            html.append("    uiDiv.style.color = 'white';\n");
            html.append("    uiDiv.style.fontFamily = 'monospace';\n");
            html.append("    uiDiv.style.fontSize = '12px';\n");
            html.append("    uiDiv.style.backgroundColor = 'rgba(0,0,0,0.7)';\n");
            html.append("    uiDiv.style.padding = '10px';\n");
            html.append("    uiDiv.style.borderRadius = '5px';\n");
            html.append("    uiDiv.innerHTML = 'Nodes: ' + nodes.length + ' | Edges: <span id=\"edgeCountDisplay\">' + edges.length + ' / ' + edges.length + '</span><br><br>';\n");
            html.append("    \n");
            html.append("    // Animation controls\n");
            html.append("    uiDiv.innerHTML += '<b>Animation:</b><br>';\n");
            html.append("    uiDiv.innerHTML += '<button id=\"playBtn\" style=\"padding:5px 10px; margin:3px; cursor:pointer;\">Play</button>';\n");
            html.append("    uiDiv.innerHTML += '<button id=\"resetBtn\" style=\"padding:5px 10px; margin:3px; cursor:pointer;\">Reset</button><br>';\n");
            html.append("    uiDiv.innerHTML += '<label>Speed: <input type=\"range\" id=\"animSpeed\" min=\"1\" max=\"100\" value=\"5\" style=\"width:80px;\"></label><span id=\"speedDisplay\">5x</span><br>';\n");
            html.append("    uiDiv.innerHTML += '<label>Progress: <input type=\"range\" id=\"edgeSlider\" min=\"0\" max=\"100\" value=\"100\" style=\"width:150px;\"></label><br><br>';\n");
            html.append("    \n");
            html.append("    // Visibility controls\n");
            html.append("    uiDiv.innerHTML += '<b>Visibility:</b><br>';\n");
            html.append("    uiDiv.innerHTML += '<input type=\"checkbox\" id=\"toggleEdges\" checked> Show Edges<br>';\n");
            html.append("    uiDiv.innerHTML += '<input type=\"checkbox\" id=\"toggleNodes\" checked> Show Nodes<br>';\n");
            html.append("    uiDiv.innerHTML += '<label>Edge Opacity: <input type=\"range\" id=\"edgeOpacity\" min=\"0\" max=\"100\" value=\"30\" style=\"width:80px;\"></label><br><br>';\n");
            html.append("    \n");
            html.append("    // Camera controls\n");
            html.append("    uiDiv.innerHTML += '<b>Camera:</b><br>';\n");
            html.append("    uiDiv.innerHTML += '<input type=\"checkbox\" id=\"toggleAutoRotate\"> Auto-Rotate<br>';\n");
            html.append("    uiDiv.innerHTML += '<label>Rotation Speed: <input type=\"range\" id=\"rotationSpeed\" min=\"1\" max=\"50\" value=\"5\" style=\"width:80px;\"></label><span id=\"rotSpeedDisplay\">5</span><br>';\n");
            html.append("    document.body.appendChild(uiDiv);\n");
            html.append("    \n");
            html.append("    // Animation event handlers\n");
            html.append("    document.getElementById('playBtn').addEventListener('click', () => {\n");
            html.append("        animationState.isPlaying = !animationState.isPlaying;\n");
            html.append("        document.getElementById('playBtn').textContent = animationState.isPlaying ? 'Pause' : 'Play';\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('resetBtn').addEventListener('click', () => {\n");
            html.append("        animationState.isPlaying = false;\n");
            html.append("        animationState.edgesShown = 0;\n");
            html.append("        animationState.framesSinceLastEdge = 0;\n");
            html.append("        updateEdgeCount(0);\n");
            html.append("        document.getElementById('playBtn').textContent = 'Play';\n");
            html.append("        document.getElementById('edgeSlider').value = 0;\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('animSpeed').addEventListener('input', (e) => {\n");
            html.append("        animationState.speed = parseInt(e.target.value);\n");
            html.append("        document.getElementById('speedDisplay').textContent = animationState.speed + 'x';\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('edgeSlider').addEventListener('input', (e) => {\n");
            html.append("        animationState.isPlaying = false;\n");
            html.append("        document.getElementById('playBtn').textContent = 'Play';\n");
            html.append("        const count = Math.floor((parseInt(e.target.value) / 100) * edges.length);\n");
            html.append("        updateEdgeCount(count);\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('toggleEdges').addEventListener('change', (e) => {\n");
            html.append("        lineSegments.visible = e.target.checked;\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('toggleNodes').addEventListener('change', (e) => {\n");
            html.append("        instancedMesh.visible = e.target.checked;\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('edgeOpacity').addEventListener('input', (e) => {\n");
            html.append("        edgeMat.opacity = parseInt(e.target.value) / 100;\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('toggleAutoRotate').addEventListener('change', (e) => {\n");
            html.append("        rotationState.autoRotate = e.target.checked;\n");
            html.append("        controls.autoRotate = e.target.checked;\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('rotationSpeed').addEventListener('input', (e) => {\n");
            html.append("        rotationState.rotationSpeed = parseInt(e.target.value);\n");
            html.append("        controls.autoRotateSpeed = rotationState.rotationSpeed;\n");
            html.append("        document.getElementById('rotSpeedDisplay').textContent = rotationState.rotationSpeed;\n");
            html.append("    });\n");
            html.append("\n");
            html.append("    // Controls\n");
            html.append("    const controls = new THREE.OrbitControls(camera, renderer.domElement);\n");
            html.append("    controls.target.set(centerX, centerY, centerZ);\n");
            html.append("    controls.autoRotate = false;\n");
            html.append("    controls.autoRotateSpeed = 5;\n");
            html.append("    controls.update();\n");
            html.append("    \n");
            html.append("    let rotationState = {\n");
            html.append("        autoRotate: false,\n");
            html.append("        rotationSpeed: 5\n");
            html.append("    };\n");
            html.append("\n");
            html.append("    window.addEventListener('resize', () => {\n");
            html.append("        camera.aspect = window.innerWidth / window.innerHeight;\n");
            html.append("        camera.updateProjectionMatrix();\n");
            html.append("        renderer.setSize(window.innerWidth, window.innerHeight);\n");
            html.append("    });\n");
            html.append("\n");
            html.append("    const startTime = performance.now();\n");
            html.append("    (function animate(){\n");
            html.append("        requestAnimationFrame(animate);\n");
            html.append("        \n");
            html.append("        // Handle animation playback\n");
            html.append("        if (animationState.isPlaying) {\n");
            html.append("            animationState.framesSinceLastEdge += animationState.speed;\n");
            html.append("            if (animationState.framesSinceLastEdge >= 10) {\n");
            html.append("                if (animationState.edgesShown < edges.length) {\n");
            html.append("                    updateEdgeCount(animationState.edgesShown + 1);\n");
            html.append("                    document.getElementById('edgeSlider').value = (animationState.edgesShown / edges.length) * 100;\n");
            html.append("                } else {\n");
            html.append("                    animationState.isPlaying = false;\n");
            html.append("                    document.getElementById('playBtn').textContent = 'Play';\n");
            html.append("                }\n");
            html.append("                animationState.framesSinceLastEdge = 0;\n");
            html.append("            }\n");
            html.append("        }\n");
            html.append("        \n");
            html.append("        controls.update();\n");
            html.append("        renderer.render(scene, camera);\n");
            html.append("    })();\n");
            html.append("    \n");
            html.append("    console.log('Visualization initialized successfully in ' + (performance.now() - startTime) + 'ms');\n");
            html.append("}\n");
            html.append("\n");
            html.append("setTimeout(initVisualization, 500);\n");
            html.append("</script>\n");
            html.append("</body>\n");
            html.append("</html>\n");

            FileWriter fw = new FileWriter(htmlPath);
            fw.write(html.toString());
            fw.close();
            
            System.out.println("Graph HTML written to: " + htmlPath);

            // Launch browser to show html
            ProcessBuilder pb = new ProcessBuilder();
            pb.command("cmd.exe", "/c", "start", htmlPath);
            pb.start();
            
            System.out.println("Opening HTML file in browser");
            
            // Register shutdown hook to clean up temp files
            final String tempFile = htmlPath;
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                try {
                    File file = new File(tempFile);
                    if (file.exists()) {
                        file.delete();
                        System.out.println("Cleaned up temp file: " + tempFile);
                    }
                } catch (Exception e) {
                    // Silently fail - it's just cleanup
                }
            }));

        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
}
