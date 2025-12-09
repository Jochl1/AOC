package helpers.viewer;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

import helpers.Edge;
import jochli.geometry.Vector3Int;

public class Graph3DViewer
{
    private static final String TEMP_DIR = "Scripts/shared/helpers/viewer/graph3d_temp";

    // Static initializer to clean up old temp files on class load
    static
    {
        cleanupOldTempFiles();
    }

    // Clean up any leftover temp files from previous runs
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
                        if (file.isFile() && file.getName().startsWith("graph3d_viewer_"))
                        {
                            if (file.delete())
                            {
                                System.out.println("Cleaned up old temp file: " + file.getName());
                            }
                        }
                    }
                }
            }
        } catch (Exception e)
        {
            // Silently fail
        }
    }

    // Overloaded method that accepts only used edges
    public static void show(Vector3Int[] points, ArrayList<Edge> allEdges, ArrayList<Edge> usedEdges)
    {
        show(points, usedEdges);
    }

    // Static method to clean up old temp files
    public static void cleanup()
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
                        if (file.delete())
                        {
                            System.out.println("Cleaned up temp file: " + file.getAbsolutePath());
                        }
                    }
                }
                // Try to delete the temp directory if empty
                tempDir.delete();
            }
        } catch (Exception e)
        {
            // Silently fail
        }
    }

    public static void show(Vector3Int[] points, ArrayList<Edge> edges)
    {
        try
        {
            // Create temp directory if it doesn't exist
            File tempDir = new File(TEMP_DIR);
            if (!tempDir.exists())
            {
                tempDir.mkdir();
            }

            // Get the root directory (project root)
            String htmlPath = TEMP_DIR + "\\graph3d_viewer_" + System.currentTimeMillis() + ".html";

            // Delete any existing temp file first
            File existingFile = new File(htmlPath);
            if (existingFile.exists())
            {
                existingFile.delete();
                System.out.println("Cleaned up previous temp file");
            }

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
                if (i > 0)
                    html.append(",");
                html.append(String.format("{id:%d, x:%d, y:%d, z:%d}", i, points[i].x, points[i].y, points[i].z));
            }
            html.append("];\n");

            html.append("const edges = [");
            for (int i = 0; i < edges.size(); i++)
            {
                if (i > 0)
                    html.append(",");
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
            html.append("    const edgeColors = [];\n");
            html.append("    edges.forEach((e, idx)=>{\n");
            html.append("        const a = nodes[e.a];\n");
            html.append("        const b = nodes[e.b];\n");
            html.append("        const startIdx = edgePositions.length / 3;\n");
            html.append("        edgePositions.push(a.x, a.y, a.z);\n");
            html.append("        edgePositions.push(b.x, b.y, b.z);\n");
            html.append("        edgeIndices.push(startIdx, startIdx + 1);\n");
            html.append("        // Store edge node indices for later lookup\n");
            html.append("        e.idx = idx;\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    const edgeGeo = new THREE.BufferGeometry();\n");
            html.append("    edgeGeo.setAttribute('position', new THREE.BufferAttribute(new Float32Array(edgePositions), 3));\n");
            html.append("    edgeGeo.setIndex(new THREE.BufferAttribute(new Uint32Array(edgeIndices), 1));\n");
            html.append("    const edgeMat = new THREE.LineBasicMaterial({ color: 0x4488ff, linewidth: 0.5, transparent: true, opacity: 0.5, fog: false });\n");
            html.append("    const lineSegments = new THREE.LineSegments(edgeGeo, edgeMat);\n");
            html.append("    lineSegments.frustumCulled = false;\n");
            html.append("    scene.add(lineSegments);\n");
            html.append("    console.log('Added ' + edges.length + ' edges');\n");
            html.append("    \n");
            html.append("    // Build adjacency list for quick connection lookup\n");
            html.append("    const adjacency = {};\n");
            html.append("    nodes.forEach(n => adjacency[n.id] = []);\n");
            html.append("    edges.forEach(e => {\n");
            html.append("        adjacency[e.a].push(e.b);\n");
            html.append("        adjacency[e.b].push(e.a);\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    // Create highlight meshes for hover interaction\n");
            html.append("    const highlightedNodes = new Set();\n");
            html.append("    const highlightMeshes = [];\n");
            html.append("    const highlightGeo = new THREE.SphereGeometry(nodeRadius * 1.5, 8, 8);\n");
            html.append("    const highlightMat = new THREE.MeshPhongMaterial({ color: 0x00ff00, emissive: 0x00aa00 });\n");
            html.append("    const connectedMat = new THREE.MeshPhongMaterial({ color: 0xffff00, emissive: 0xaaaa00 });\n");
            html.append("    const darkGrayMat = new THREE.MeshPhongMaterial({ color: 0x333333, emissive: 0x1a1a1a });\n");
            html.append("    const darkGrayEdgeMat = new THREE.LineBasicMaterial({ color: 0x444444, linewidth: 0.5, transparent: true, opacity: 0.15, fog: false });\n");
            html.append("    \n");
            html.append("    // Highlighting state\n");
            html.append("    let highlightingEnabled = true;\n");
            html.append("    let currentNetworkNodes = new Set();\n");
            html.append("    let networkLineSegments = null;\n");
            html.append("    let highlightEdgeMat = new THREE.LineBasicMaterial({ color: 0xff0000, linewidth: 0.5, transparent: true, opacity: 0.5, fog: false });\n");
            html.append("    \n");
            html.append("    function clearHighlights() {\n");
            html.append("        // Remove highlight meshes\n");
            html.append("        highlightedNodes.forEach(idx => {\n");
            html.append("            scene.remove(highlightMeshes[idx]);\n");
            html.append("        });\n");
            html.append("        highlightedNodes.clear();\n");
            html.append("        currentNetworkNodes.clear();\n");
            html.append("        \n");
            html.append("        // Remove network line segments if they exist\n");
            html.append("        if (networkLineSegments) {\n");
            html.append("            scene.remove(networkLineSegments);\n");
            html.append("            networkLineSegments = null;\n");
            html.append("        }\n");
            html.append("        \n");
            html.append("        // Restore original colors to nodes and edges\n");
            html.append("        nodeMat.color.setHex(0xff5533);\n");
            html.append("        nodeMat.emissive.setHex(0xff2200);\n");
            html.append("        edgeMat.color.setHex(0x4488ff);\n");
            html.append("        edgeMat.opacity = 0.5;\n");
            html.append("        instancedMesh.material = nodeMat;\n");
            html.append("        lineSegments.material = edgeMat;\n");
            html.append("    }\n");
            html.append("    \n");
            html.append("    function highlightNode(nodeIdx, isCentral) {\n");
            html.append("        if (highlightedNodes.has(nodeIdx)) return;\n");
            html.append("        const n = nodes[nodeIdx];\n");
            html.append("        const hlMesh = new THREE.Mesh(highlightGeo, isCentral ? highlightMat : connectedMat);\n");
            html.append("        hlMesh.position.set(n.x, n.y, n.z);\n");
            html.append("        hlMesh.frustumCulled = false;\n");
            html.append("        scene.add(hlMesh);\n");
            html.append("        highlightMeshes[nodeIdx] = hlMesh;\n");
            html.append("        highlightedNodes.add(nodeIdx);\n");
            html.append("    }\n");
            html.append("    \n");
            html.append("    // Raycasting setup\n");
            html.append("    const raycaster = new THREE.Raycaster();\n");
            html.append("    const mouse = new THREE.Vector2();\n");
            html.append("    let hoveredNodeIdx = -1;\n");
            html.append("    \n");
            html.append("    // Create a simple picking mesh for raycasting\n");
            html.append("    const pickingGeo = new THREE.SphereGeometry(nodeRadius * 2, 8, 8);\n");
            html.append("    const pickingMat = new THREE.MeshBasicMaterial({ transparent: true, opacity: 0 });\n");
            html.append("    const pickingMesh = new THREE.InstancedMesh(pickingGeo, pickingMat, nodes.length);\n");
            html.append("    const pickMatrix = new THREE.Matrix4();\n");
            html.append("    nodes.forEach((n, idx) => {\n");
            html.append("        pickMatrix.setPosition(n.x, n.y, n.z);\n");
            html.append("        pickingMesh.setMatrixAt(idx, pickMatrix);\n");
            html.append("    });\n");
            html.append("    pickingMesh.instanceMatrix.needsUpdate = true;\n");
            html.append("    scene.add(pickingMesh);\n");
            html.append("    \n");
            html.append("    // Function to create white edges for the highlighted network\n");
            html.append("    function createNetworkEdges(networkNodes) {\n");
            html.append("        const networkEdgePositions = [];\n");
            html.append("        const networkEdgeIndices = [];\n");
            html.append("        \n");
            html.append("        edges.forEach((e) => {\n");
            html.append("            // Only include edges where both nodes are in the network\n");
            html.append("            if (networkNodes.has(e.a) && networkNodes.has(e.b)) {\n");
            html.append("                const a = nodes[e.a];\n");
            html.append("                const b = nodes[e.b];\n");
            html.append("                const startIdx = networkEdgePositions.length / 3;\n");
            html.append("                networkEdgePositions.push(a.x, a.y, a.z);\n");
            html.append("                networkEdgePositions.push(b.x, b.y, b.z);\n");
            html.append("                networkEdgeIndices.push(startIdx, startIdx + 1);\n");
            html.append("            }\n");
            html.append("        });\n");
            html.append("        \n");
            html.append("        if (networkEdgePositions.length === 0) return null;\n");
            html.append("        \n");
            html.append("        const networkEdgeGeo = new THREE.BufferGeometry();\n");
            html.append("        networkEdgeGeo.setAttribute('position', new THREE.BufferAttribute(new Float32Array(networkEdgePositions), 3));\n");
            html.append("        networkEdgeGeo.setIndex(new THREE.BufferAttribute(new Uint32Array(networkEdgeIndices), 1));\n");
            html.append("        const networkLineSegments = new THREE.LineSegments(networkEdgeGeo, highlightEdgeMat);\n");
            html.append("        networkLineSegments.frustumCulled = false;\n");
            html.append("        return networkLineSegments;\n");
            html.append("    }\n");
            html.append("    \n");
            html.append("    // Function to find all connected nodes using BFS\n");
            html.append("    function getConnectedNetwork(startNode) {\n");
            html.append("        const visited = new Set();\n");
            html.append("        const queue = [startNode];\n");
            html.append("        visited.add(startNode);\n");
            html.append("        \n");
            html.append("        while (queue.length > 0) {\n");
            html.append("            const current = queue.shift();\n");
            html.append("            const neighbors = adjacency[current] || [];\n");
            html.append("            \n");
            html.append("            neighbors.forEach(neighbor => {\n");
            html.append("                if (!visited.has(neighbor)) {\n");
            html.append("                    visited.add(neighbor);\n");
            html.append("                    queue.push(neighbor);\n");
            html.append("                }\n");
            html.append("            });\n");
            html.append("        }\n");
            html.append("        \n");
            html.append("        return visited;\n");
            html.append("    }\n");
            html.append("    \n");
            html.append("    document.addEventListener('mousemove', (event) => {\n");
            html.append("        if (!highlightingEnabled) return;\n");
            html.append("        \n");
            html.append("        mouse.x = (event.clientX / window.innerWidth) * 2 - 1;\n");
            html.append("        mouse.y = -(event.clientY / window.innerHeight) * 2 + 1;\n");
            html.append("        \n");
            html.append("        raycaster.setFromCamera(mouse, camera);\n");
            html.append("        const intersects = raycaster.intersectObject(pickingMesh);\n");
            html.append("        \n");
            html.append("        if (intersects.length > 0) {\n");
            html.append("            const newHovered = intersects[0].instanceId;\n");
            html.append("            if (newHovered !== hoveredNodeIdx) {\n");
            html.append("                clearHighlights();\n");
            html.append("                hoveredNodeIdx = newHovered;\n");
            html.append("                \n");
            html.append("                // Get all nodes in the same connected network\n");
            html.append("                const networkNodes = getConnectedNetwork(hoveredNodeIdx);\n");
            html.append("                currentNetworkNodes = networkNodes;\n");
            html.append("                \n");
            html.append("                // Fade non-highlighted nodes\n");
            html.append("                nodeMat.color.setHex(0x333333);\n");
            html.append("                nodeMat.emissive.setHex(0x1a1a1a);\n");
            html.append("                edgeMat.color.setHex(0xcccccc);\n");
            html.append("                edgeMat.opacity = 0.5;\n");
            html.append("                instancedMesh.material = nodeMat;\n");
            html.append("                lineSegments.material = edgeMat;\n");
            html.append("                \n");
            html.append("                // Create white edges for the network\n");
            html.append("                networkLineSegments = createNetworkEdges(networkNodes);\n");
            html.append("                if (networkLineSegments) {\n");
            html.append("                    scene.add(networkLineSegments);\n");
            html.append("                }\n");
            html.append("                \n");
            html.append("                // Highlight the central (hovered) node in green\n");
            html.append("                highlightNode(hoveredNodeIdx, true);\n");
            html.append("                \n");
            html.append("                // Highlight all other nodes in the network in yellow\n");
            html.append("                networkNodes.forEach(nodeIdx => {\n");
            html.append("                    if (nodeIdx !== hoveredNodeIdx) {\n");
            html.append("                        highlightNode(nodeIdx, false);\n");
            html.append("                    }\n");
            html.append("                });\n");
            html.append("            }\n");
            html.append("        } else {\n");
            html.append("            if (hoveredNodeIdx !== -1) {\n");
            html.append("                clearHighlights();\n");
            html.append("                hoveredNodeIdx = -1;\n");
            html.append("            }\n");
            html.append("        }\n");
            html.append("    });\n");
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
            html.append(
                    "    uiDiv.innerHTML += '<label>Speed: <input type=\"range\" id=\"animSpeed\" min=\"1\" max=\"100\" value=\"5\" style=\"width:80px;\"></label><span id=\"speedDisplay\">5x</span><br>';\n");
            html.append("    uiDiv.innerHTML += '<label>Progress: <input type=\"range\" id=\"edgeSlider\" min=\"0\" max=\"100\" value=\"100\" style=\"width:150px;\"></label><br><br>';\n");
            html.append("    \n");
            html.append("    // Visibility controls\n");
            html.append("    uiDiv.innerHTML += '<b>Visibility:</b><br>';\n");
            html.append("    uiDiv.innerHTML += '<input type=\"checkbox\" id=\"toggleEdges\" checked> Show Edges<br>';\n");
            html.append("    uiDiv.innerHTML += '<input type=\"checkbox\" id=\"toggleNodes\" checked> Show Nodes<br>';\n");
            html.append("    uiDiv.innerHTML += '<input type=\"checkbox\" id=\"toggleHighlighting\" checked> Network Highlighting<br>';\n");
            html.append("    uiDiv.innerHTML += '<label>Edge Opacity: <input type=\"range\" id=\"edgeOpacity\" min=\"0\" max=\"100\" value=\"30\" style=\"width:80px;\"></label><br><br>';\n");
            html.append("    \n");
            html.append("    // Camera controls\n");
            html.append("    uiDiv.innerHTML += '<b>Camera:</b><br>';\n");
            html.append("    uiDiv.innerHTML += '<input type=\"checkbox\" id=\"toggleAutoRotate\"> Auto-Rotate<br>';\n");
            html.append(
                    "    uiDiv.innerHTML += '<label>Rotation Speed: <input type=\"range\" id=\"rotationSpeed\" min=\"1\" max=\"50\" step=\"1\" value=\"5\" style=\"width:80px;\"></label><span id=\"rotSpeedDisplay\">5.00</span><br>';\n");
            html.append("    uiDiv.innerHTML += '<b>Rotation Axis:</b><br>';\n");
            html.append(
                    "    uiDiv.innerHTML += 'X: <input type=\"range\" id=\"axisX\" min=\"-1\" max=\"1\" step=\"0.1\" value=\"0\" style=\"width:60px;\"> <span id=\"axisXDisplay\">0.00</span><br>';\n");
            html.append(
                    "    uiDiv.innerHTML += 'Y: <input type=\"range\" id=\"axisY\" min=\"-1\" max=\"1\" step=\"0.1\" value=\"1\" style=\"width:60px;\"> <span id=\"axisYDisplay\">1.00</span><br>';\n");
            html.append(
                    "    uiDiv.innerHTML += 'Z: <input type=\"range\" id=\"axisZ\" min=\"-1\" max=\"1\" step=\"0.1\" value=\"0\" style=\"width:60px;\"> <span id=\"axisZDisplay\">0.00</span><br>';\n");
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
            html.append("    document.getElementById('toggleHighlighting').addEventListener('change', (e) => {\n");
            html.append("        highlightingEnabled = e.target.checked;\n");
            html.append("        if (!highlightingEnabled) {\n");
            html.append("            clearHighlights();\n");
            html.append("        }\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('edgeOpacity').addEventListener('input', (e) => {\n");
            html.append("        edgeMat.opacity = parseInt(e.target.value) / 100;\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('toggleAutoRotate').addEventListener('change', (e) => {\n");
            html.append("        rotationState.autoRotate = e.target.checked;\n");
            html.append("        controls.autoRotate = false;\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('rotationSpeed').addEventListener('input', (e) => {\n");
            html.append("        rotationState.rotationSpeed = parseFloat(e.target.value);\n");
            html.append("        controls.autoRotateSpeed = rotationState.rotationSpeed;\n");
            html.append("        document.getElementById('rotSpeedDisplay').textContent = rotationState.rotationSpeed.toFixed(2);\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('axisX').addEventListener('input', (e) => {\n");
            html.append("        rotationState.axisX = parseFloat(e.target.value);\n");
            html.append("        document.getElementById('axisXDisplay').textContent = rotationState.axisX.toFixed(2);\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('axisY').addEventListener('input', (e) => {\n");
            html.append("        rotationState.axisY = parseFloat(e.target.value);\n");
            html.append("        document.getElementById('axisYDisplay').textContent = rotationState.axisY.toFixed(2);\n");
            html.append("    });\n");
            html.append("    \n");
            html.append("    document.getElementById('axisZ').addEventListener('input', (e) => {\n");
            html.append("        rotationState.axisZ = parseFloat(e.target.value);\n");
            html.append("        document.getElementById('axisZDisplay').textContent = rotationState.axisZ.toFixed(2);\n");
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
            html.append("        rotationSpeed: 5,\n");
            html.append("        axisX: 0,\n");
            html.append("        axisY: 1,\n");
            html.append("        axisZ: 0\n");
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
            html.append("        // Manual rotation based on axis if auto-rotate is on\n");
            html.append("        if (rotationState.autoRotate && (rotationState.axisX !== 0 || rotationState.axisY !== 0 || rotationState.axisZ !== 0)) {\n");
            html.append("            const angle = (rotationState.rotationSpeed / 1000) * 0.01;\n");
            html.append("            const axis = new THREE.Vector3(rotationState.axisX, rotationState.axisY, rotationState.axisZ);\n");
            html.append("            const quaternion = new THREE.Quaternion();\n");
            html.append("            quaternion.setFromAxisAngle(axis, angle);\n");
            html.append("            camera.position.applyQuaternion(quaternion);\n");
            html.append("        }\n");
            html.append("        \n");
            html.append("        // Manual rotation based on axis if auto-rotate is on\n");
            html.append("        if (rotationState.autoRotate) {\n");
            html.append("            const len = Math.sqrt(rotationState.axisX*rotationState.axisX + rotationState.axisY*rotationState.axisY + rotationState.axisZ*rotationState.axisZ);\n");
            html.append("            if (len > 0.01) {\n");
            html.append("                const angle = (rotationState.rotationSpeed * 0.0001);\n");
            html.append("                const normalX = rotationState.axisX / len;\n");
            html.append("                const normalY = rotationState.axisY / len;\n");
            html.append("                const normalZ = rotationState.axisZ / len;\n");
            html.append("                const axis = new THREE.Vector3(normalX, normalY, normalZ);\n");
            html.append("                const quaternion = new THREE.Quaternion();\n");
            html.append("                quaternion.setFromAxisAngle(axis, angle);\n");
            html.append("                const offset = new THREE.Vector3().copy(camera.position).sub(controls.target);\n");
            html.append("                offset.applyQuaternion(quaternion);\n");
            html.append("                camera.position.copy(controls.target).add(offset);\n");
            html.append("            }\n");
            html.append("        }\n");
            html.append("        \n");
            html.append("        controls.update();\n");
            html.append("        renderer.render(scene, camera);\n");
            html.append("    })();\n");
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
                deleteFileWithRetry(new File(tempFile), 10);
            }));

        } catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    // Helper method to delete file with retries (in case browser still has it
    // locked)
    private static void deleteFileWithRetry(File file, int maxRetries)
    {
        for (int i = 0; i < maxRetries; i++)
        {
            try
            {
                if (file.exists())
                {
                    if (file.delete())
                    {
                        System.out.println("Cleaned up temp file: " + file.getAbsolutePath());
                        return;
                    }
                } else
                {
                    return; // File already gone
                }
            } catch (Exception e)
            {
                // Retry
            }

            // Wait a bit before retrying
            try
            {
                Thread.sleep(50);
            } catch (InterruptedException e)
            {
                break;
            }
        }

        // If we couldn't delete it, mark it for deletion on exit
        try
        {
            file.deleteOnExit();
            System.out.println("Marked temp file for deletion on exit: " + file.getAbsolutePath());
        } catch (Exception e)
        {
            // Silently fail
        }
    }
}
