import java.util.Scanner;

public class VetorSemRepeticao {

public static int buscaSequencial(int[] v, int tam, int x) {
for (int i = 0; i < tam; i++) {
if (v[i] == x) {
return i;
}
}
return -1;
}

public static void preencherVetorDigitacao(int[] v, Scanner input) {
for (int i = 0; i < v.length; i++) {
System.out.print("Digite o " + (i + 1) + "º número: ");
v[i] = input.nextInt();
}
}

public static void preencherVetorDigitacaoSemRepeticao(int[] v, Scanner input) {
for (int i = 0; i < v.length; i++) {
int valor;
boolean valorRepetido;

do {
System.out.print("Digite o " + (i + 1) + "º número: ");
valor = input.nextInt();

valorRepetido = (buscaSequencial(v, i, valor) != -1);

if (valorRepetido) {
System.out.println(" Valor " + valor + " já foi digitado! Digite um valor diferente.");
}

} while (valorRepetido);

v[i] = valor;

System.out.print("Valores inseridos até agora: ");
for (int j = 0; j <= i; j++) {
System.out.print(v[j] + " ");
}
System.out.println("(" + (i + 1) + "/10)");
System.out.println();
}
}

public static void exibirVetor(int[] v) {
System.out.print("Vetor final: ");
for (int i = 0; i < v.length; i++) {
System.out.print(v[i] + " ");
}
System.out.println();
}

public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
int[] vetor = new int[10];

System.out.println("Digite 10 números diferentes:");

preencherVetorDigitacaoSemRepeticao(vetor, scanner);

System.out.print("Vetor criado: ");
for (int i = 0; i < vetor.length; i++) {
System.out.print(vetor[i] + " ");
}
System.out.println();

scanner.close();
}
}