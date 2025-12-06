package ie.stu.app

import ie.stu.utils.QueryFactoryBuilder

class QueryFactoryBuilderAdaptorImpl(
    private val queryFactoryBuilder: QueryFactoryBuilder
) : QueryFactoryBuilderAdaptor {

    override fun createQuery(parameters: Map<String, Any>): String {
        return queryFactoryBuilder.buildQuery(parameters)
    }

    override fun createSelectQuery(table: String, columns: List<String>, where: Map<String, Any>): String {
        return queryFactoryBuilder.buildSelectQuery(table, columns, where)
    }
}
