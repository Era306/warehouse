fun main(){
    val fileName = "products.txt"
    val warehouse = Warehouse()

    while(true) {
        println("\n1. Add product")
        println("2. Search by name")
        println("3. Search by date")
        println("4. Winter products")
        println("5. Remove zero quantity")
        println("6. Show all")
        println("7. Save and Exit")

        when(readLine()){
            "1" -> {
                println("Name: ")
                val name = readLine()!!
                println("Season: ")
                val season = readLine()!!
                println("Quantity: ")
                val quantity = readLine()!!.toInt()
                println("Price: ")
                val price = readLine()!!.toDouble()
                println("Date: ")
                val date = readLine()!!
                println("Type: ")
                val type = readLine()!!
                warehouse.addProduct(Product(name, season, quantity, price, date, type))
            }
            "2" -> {
                println("Enter name:")
                val name = readLine()!!
                warehouse.searchByName(name).forEach { println(it) }
            }
            "3" -> {
                println("Enter date:")
                val date = readLine()!!
                warehouse.date(date).forEach { println(it) }
            }
            "4" -> {
                println("Enter season:")
                val season = readLine()!!
                warehouse.season(season).forEach { println(it) }
            }
            "5" -> {
                warehouse.removeZeroQuantity()
                println("Removed!")
            }
            "6" -> {
                warehouse.showAll()
            }
            "7" -> {
                warehouse.saveToFile(fileName)
                println("Saved. Bye!")
                break
            }
        }
    }


}