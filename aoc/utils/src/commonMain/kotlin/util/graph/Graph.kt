package util.graph

class Graph<T>: Collection<GraphNode<T>> {

    val nodes: Set<GraphNode<T>>
        field = mutableSetOf()

    override val size: Int get() = nodes.size

    fun addNode(node: GraphNode<T>) = nodes.add(node)
    fun addNode(value: T) = GraphNode(value).also(::addNode)

    fun addEdge(from: GraphNode<T>, to: GraphNode<T>) {
        require(from in nodes) { "Source node not in graph" }
        require(to in nodes) { "Destination node not in graph" }
        from connectTo to
    }

    operator fun plusAssign(node: GraphNode<T>) { addNode(node) }

    override fun isEmpty(): Boolean = nodes.isEmpty()
    override fun contains(element: GraphNode<T>): Boolean = element in nodes
    override fun containsAll(elements: Collection<GraphNode<T>>): Boolean = nodes.containsAll(elements)
    override fun iterator(): Iterator<GraphNode<T>> = nodes.iterator()

}