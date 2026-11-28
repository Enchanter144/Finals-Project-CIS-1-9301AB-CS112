public class Book {
    //this is the Data Set
    //this is also a class(template) that defines object called "Book"

    //Initialize attributes
    String title = "";
    String category = "";
    int amountAvailable = 0;

    //constructor, initializes "Book" in these (Attribute1,Attribute2,Attribute3)'s, this constructor is for [object initialization]
    //essentially it determines what the initial Attributes for every created "Book" object
    public Book(String category, String title , int amountAvailable){
        //modify this if needed,
        //feel free to add a Boolean value to express if the book is already borrowed, add an int value for price and etc
        this.title = title;
        this.category = category;
        this.amountAvailable = amountAvailable;

    }

    //The actual Array, "bookInventory" is the name of the array, the array uses the attributes of "Book"
    public static Book[] bookInventory = {//stores the created object
            //makes a new object, this constructor is for [Object creation]
            //DO NOT USE FIXED INDEX POINTER, assume that any book can be removed and added at any time
            //i will add/delete more books later to check (this is extra points for our team i imagine)

            //use AI if you don't feel like manually inserting new variables to each index (if you will, make sure the format is the same)
            new Book("Fiction", "Star Wars", 3),//index0
            new Book("Fiction", "The Stranger", 2),//index1
            new Book("Fiction", "To Kill a Mockingbird", 3),//index2
            new Book("Fiction", "1984", 3),//index3
            new Book("Fiction", "The Great Gatsby", 2),//index4

            new Book("History", "The Rise and Fall of the Third Reich", 2),//index5
            new Book("History", "The Destruction of the European Jews", 1),//index6
            new Book("History", "Guns, Germs, and Steel", 2),//index7
            new Book("History", "SPQR", 2),//index8
            new Book("History", "A People's History of the United States", 2),//index9

            new Book("Occult", "Ars Goetia", 1),//index10
            new Book("Occult", "The Kybalion", 2),//index11
            new Book("Occult", "Three Books of Occult Philosophy", 1),//index12
            new Book("Occult", "The Book of Abramelin", 1),//index13
            new Book("Occult", "The Book of the Law", 1),//index14

            new Book("Fantasy", "The Hobbit", 3),//index15
            new Book("Fantasy", "The Fellowship of the Ring", 2),//index16
            new Book("Fantasy", "A Wizard of Earthsea", 2),//index17
            new Book("Fantasy", "Harry Potter and the Philosopher's Stone", 3),//index18
            new Book("Fantasy", "The Name of the Wind", 2),//index19

            new Book("Science Fiction", "Dune", 3),//index20
            new Book("Science Fiction", "Foundation", 2),//index21
            new Book("Science Fiction", "Neuromancer", 2),//index22
            new Book("Science Fiction", "Ender's Game", 2),//index23
            new Book("Science Fiction", "The Martian", 3),//index24
    };
    //access the array using: Book nameOfVariable = Book.bookInventory[indexNo.];
    //datatype variable = directory.arrayname[index];
}
