package com.example.helloworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.helloworld.ui.theme.HelloWorldTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            HelloWorldTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    KotlinCheatSheet(
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}

@Composable
fun KotlinCheatSheet(
    modifier: Modifier = Modifier
) {

    // ======================================================
    // VAL
    // Usado quando o valor não precisa mudar.
    // ======================================================

    val nomeDoJogo = "Kotlin Quest"

    // TESTE:
    // nomeDoJogo = "Outro Nome"



    // ======================================================
    // VAR
    // Usado quando o valor pode mudar.
    // ======================================================

    var nivel = 1

    nivel = 2
    nivel = 3



    // ======================================================
    // TIPOS BÁSICOS
    // ======================================================

    val nome = "Kheyla"      // String
    val idade = 21           // Int
    val altura = 1.68        // Double
    val estudante = true     // Boolean



    // ======================================================
    // INFERÊNCIA DE TIPO
    // Kotlin identifica o tipo automaticamente.
    // ======================================================

    val cidade = "São Paulo"

    // TESTE:
    // cidade = 123



    // ======================================================
    // NULLABLE
    // Pode conter um valor ou null.
    // ======================================================

    var sobrenome: String? = "Paucara"

    val quantidadeLetras = sobrenome?.length

    // TESTE:
    // sobrenome = null



    // ======================================================
    // CONCATENAÇÃO
    // Junta vários textos.
    // ======================================================

    val fraseConcatenacao =
        "Olá " + nome + "!"



    // ======================================================
    // STRING TEMPLATE
    // Forma mais comum de montar textos no Kotlin.
    // ======================================================

    val fraseTemplate =
        "Olá $nome!"

    val fraseTemplate2 =
        "Olá $nome, você tem $idade anos."

    val fraseTemplate3 =
        "$nome mora em $cidade."



    // ======================================================
    // OPERAÇÕES MATEMÁTICAS
    // ======================================================

    val numero1 = 10
    val numero2 = 5

    val soma = numero1 + numero2
    val subtracao = numero1 - numero2
    val multiplicacao = numero1 * numero2
    val divisao = numero1 / numero2
    val resto = numero1 % numero2



    // ======================================================
    // BOOLEAN
    // Retorna true ou false.
    // ======================================================

    val maiorDeIdade = idade >= 18



    // ======================================================
    // IF / ELSE
    // Executa um bloco dependendo da condição.
    // ======================================================

    val resultadoMaioridade =
        if (idade >= 18) {
            "Maior de idade"
        } else {
            "Menor de idade"
        }



    // ======================================================
    // LIST
    // Coleção ordenada.
    // ======================================================

    val linguagens = listOf(
        "Kotlin",
        "Java",
        "Python"
    )



    // ======================================================
    // ARRAY
    // Tamanho fixo.
    // ======================================================

    val numeros = arrayOf(
        10,
        20,
        30
    )



    // ======================================================
    // SET
    // Não aceita valores repetidos.
    // ======================================================

    val tecnologias = setOf(
        "Kotlin",
        "Kotlin",
        "Java"
    )



    // ======================================================
    // MAP
    // Estrutura chave -> valor.
    // ======================================================

    val pessoa = mapOf(
        "Nome" to nome,
        "Cidade" to cidade
    )



    // ======================================================
    // FUNÇÕES
    // ======================================================

    fun somar(a: Int, b: Int): Int {
        return a + b
    }

    val resultadoSoma = somar(5, 10)


    val variavel = ""
    val resultado = """

KOTLIN - RESUMO DE ESTUDOS

=================================

VAL

Nome do jogo:
$nomeDoJogo

=================================

VAR

Nível:
$nivel

=================================

TIPOS

Nome: $nome

Idade: $idade

Altura: $altura

Estudante: $estudante

=================================

INFERÊNCIA DE TIPOS

Cidade:
$cidade

=================================

NULLABLE

Sobrenome:
$sobrenome

Quantidade de letras:
$quantidadeLetras

=================================

CONCATENAÇÃO

$fraseConcatenacao

=================================

STRING TEMPLATE

$fraseTemplate

$fraseTemplate2

$fraseTemplate3

=================================

OPERAÇÕES

10 + 5 = $soma

10 - 5 = $subtracao

10 * 5 = $multiplicacao

10 / 5 = $divisao

10 % 5 = $resto

=================================

BOOLEAN

Maior de idade:
$maiorDeIdade

=================================

IF / ELSE

$resultadoMaioridade

=================================

LIST

${linguagens.joinToString()}

=================================

ARRAY

${numeros.joinToString()}

=================================

SET

${tecnologias.joinToString()}

=================================

MAP

$pessoa

=================================

FUNÇÃO

somar(5, 10)

Resultado:
$resultadoSoma

=================================

LEMBRETES

val = não muda

var = pode mudar

String = texto

Int = número inteiro

Double = decimal

Boolean = true ou false

String? = aceita null

+ = concatenação

$variavel = String Template

=================================

    """.trimIndent()

    Text(
        text = resultado,
        modifier = modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun KotlinCheatSheetPreview() {
    HelloWorldTheme {
        KotlinCheatSheet()
    }
}