package ie.stu.app

interface QueryFactoryBuilderAdaptor {
    fun createQuery(parameters: Map<String, Any>): String
    fun createSelectQuery(table: String, columns: List<String>, where: Map<String, Any> = emptyMap()): String
}
