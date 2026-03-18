import java.io.File

class Warehouse{
    private var products: MutableList<Product> = mutableListOf()

    fun addProduct(product: Product){
        products.add(product)
    }

    fun searchByName(name: String) : List<Product>{
        return products.filter { it.name.lowercase() == name.lowercase()} .sortedBy { it.name }
    }
    fun date(date: String) : List<Product>{
        return products.filter { it.date == date }.sortedBy { it.name }
    }
    fun season(season: String) : List<Product>{
        return products.filter { it.season.lowercase() == season.lowercase()} .sortedBy { it.name }
    }
    fun removeZeroQuantity(){
        products.removeIf { it.quantity == 0 }
    }
    fun saveToFile(fileName: String){
        val file = File(fileName)
        file.printWriter().use { out ->
            for(p in products){
                out.println("${p.name}," + "${p.season}," + "${p.quantity}," + "${p.price}," + "${p.date}," + "${p.type}")
            }
        }
    fun showAll(){
        for(p in products.sortedBy { it.name }) {
            println(p)
        }
    }
    }
}
