package util.graph

data class GraphNode<T>(val value: T) {

    val edges: Set<GraphNode<T>>
        field = mutableSetOf()

    internal infix fun connectTo(node: GraphNode<T>) { edges.add(node) }

}