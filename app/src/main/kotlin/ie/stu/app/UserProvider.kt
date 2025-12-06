package ie.stu.app

class UserProvider(
    private val queryAdaptor: QueryFactoryBuilderAdaptor
) {
    fun findUserById(userId: String): String {
        return queryAdaptor.createSelectQuery(
            table = "users",
            columns = listOf("id", "name", "email"),
            where = mapOf("id" to userId)
        )
    }

    fun findUsersByName(name: String): String {
        return queryAdaptor.createSelectQuery(
            table = "users",
            columns = listOf("id", "name", "email"),
            where = mapOf("name" to name)
        )
    }

    fun getAllUsers(): String {
        return queryAdaptor.createSelectQuery(
            table = "users",
            columns = listOf("id", "name", "email")
        )
    }
}
