import kotlin.system.exitProcess

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

data class Validation(val operation: (String) -> Boolean, val message : String);


fun main() {
    val rules : Array<Validation> = arrayOf(
        Validation({txt -> txt.isEmpty() }, "Password can't be empty"),
        Validation({txt -> txt.length < 10 }, "Password needs at least 10 characters"),
        Validation({txt -> !Regex("[^A-Za-z0-9]").containsMatchIn(txt) }, "Password needs Special characters"),
        Validation({txt -> !Regex("[A-Z]").containsMatchIn(txt) }, "Password needs capital letters"),
        Validation({txt -> !Regex("""\d""").containsMatchIn(txt) }, "Password needs numbers"),
        Validation({txt -> !Regex("blorbo", RegexOption.IGNORE_CASE).containsMatchIn(txt) }, "Password needs the 'blorbo'"),
        Validation({txt -> !Regex("1945").containsMatchIn(txt) }, "Password needs the year where ww2 ended"),
        Validation({txt -> !Regex("[\uD83C\uDF00-\uD83E\uDDFF]").containsMatchIn(txt) }, "Password needs an emoji")
    )

    var loop : Boolean =  true
    var result : Boolean = false
    while(loop){
        println("\nType your password:")
        val passwordInput = readlnOrNull() ?: ""

        for(rule in rules) {
            if(rule.operation(passwordInput)){
                System.out.println(rule.message)
                result = false
                break
            } else {
                result = true
            }
        }

        if(result) {
            println("\nYOU WIN!!!!!")
            loop = false
        }

    }
}