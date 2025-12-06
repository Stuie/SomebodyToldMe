package ie.stu.app

import ie.stu.utils.QueryFactoryBuilder

fun main() {
    val queryFactoryBuilder = QueryFactoryBuilder()
    val adaptor: QueryFactoryBuilderAdaptor = QueryFactoryBuilderAdaptorImpl(queryFactoryBuilder)
    val userProvider = UserProvider(adaptor)

    println("Find user by ID:")
    println(userProvider.findUserById("123"))

    println("\nFind users by name:")
    println(userProvider.findUsersByName("John"))

    println("\nGet all users:")
    println(userProvider.getAllUsers())
}
