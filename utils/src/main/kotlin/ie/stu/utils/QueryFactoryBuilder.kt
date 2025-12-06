package ie.stu.utils

class QueryFactoryBuilder {
    fun buildQuery(parameters: Map<String, Any>): String {
        return parameters.entries.joinToString(" AND ") { (key, value) ->
            "$key = '$value'"
        }
    }

    fun buildSelectQuery(table: String, columns: List<String>, where: Map<String, Any> = emptyMap()): String {
        val columnList = columns.joinToString(", ")
        val whereClause = if (where.isNotEmpty()) " WHERE ${buildQuery(where)}" else ""
        return "SELECT $columnList FROM $table$whereClause"
    }
}
