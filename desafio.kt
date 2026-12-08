// [Template no Kotlin Playground](https://pl.kotl.in/WcteahpyN)


enum class Nivel {
    BASICO,
    INTERMEDIARIO,
    DIFICIL
}

class Usuario(val nome: String)

data class ConteudoEducacional(
    var nome: String,
    val duracao: Int = 60
)

data class Formacao(
    val nome: String,
    val nivel: Nivel,
    var conteudos: List<ConteudoEducacional>
) {

    val inscritos = mutableListOf<Usuario>()

    fun matricular(usuario: Usuario) {
        inscritos.add(usuario)
        println("${usuario.nome} matriculado na formação $nome!")
    }

    fun listarInscritos() {
        println("\nAlunos inscritos em $nome:")

        inscritos.forEach {
            println("- ${it.nome}")
        }
    }

    fun listarConteudos() {
        println("\nConteúdos da formação $nome:")

        conteudos.forEach {
            println("- ${it.nome} (${it.duracao} minutos)")
        }
    }
}

fun main() {

    // Criando usuários
    val aluno1 = Usuario("Vitória")
    val aluno2 = Usuario("Gabriela")
    val aluno3 = Usuario("Caroline")

    // Criando conteúdos educacionais
    val kotlin = ConteudoEducacional("Introdução ao Kotlin", 120)
    val poo = ConteudoEducacional("Programação Orientada a Objetos", 90)
    val android = ConteudoEducacional("Desenvolvimento Android", 180)

    // Criando formação
    val formacaoAndroid = Formacao(
        nome = "Desenvolvimento Android com Kotlin",
        nivel = Nivel.INTERMEDIARIO,
        conteudos = listOf(kotlin, poo, android)
    )

    // Realizando matrículas
    formacaoAndroid.matricular(aluno1)
    formacaoAndroid.matricular(aluno2)
    formacaoAndroid.matricular(aluno3)

    // Exibindo informações
    println("\nFormação: ${formacaoAndroid.nome}")
    println("Nível: ${formacaoAndroid.nivel}")

    formacaoAndroid.listarConteudos()
    formacaoAndroid.listarInscritos()
}

