import java.util.Random;

public class Main4N {
    public static void main(String []args)
    {
        int tl = 5, j = 0;
        int []excluir = new int[tl];
        int []numeros = new int[tl];
        int num;
        Random r = new Random();
        Arvore bmais = new Arvore(4);

        // sortear 5 posições únicas entre 0 e 199
        while (j < tl) {
            num = r.nextInt(200);
            if (!existe(excluir, j, num)) {
                excluir[j] = num;
                j++;
            }
        }

        j = 0;

        for (int i = 0; i < 200; i++) {
            num = r.nextInt(10000);

            // se a posição i está na lista de exclusões,
            // salva o número inserido
            if (estaNaLista(excluir, i)) {
                numeros[j++] = num;
            }

            bmais.inserir(num);
        }

        System.out.println("-----------------------------------In Ordem:-----------------------------------");
        bmais.inOrdem();
        System.out.println("-----------------------------------Exibir Folhas:-----------------------------------");
        bmais.exibirfolhas();
        System.out.println("-----------------------------------Exclusão:-----------------------------------");

        System.out.print("Números excluídos: ");
        for (int i = 0; i < tl; i++) {
            System.out.print(numeros[i] + " - ");
            bmais.excluir(numeros[i]);
        }

        System.out.println("\n-----------------------------------Exibir Folhas Após Exclusão:-----------------------------------");
        bmais.exibirfolhas();
    }

    private static boolean existe(int[] vet, int limite, int valor) {
        for (int i = 0; i < limite; i++)
            if (vet[i] == valor)
                return true;
        return false;
    }

    private static boolean estaNaLista(int[] vet, int valor) {
        for (int x : vet)
            if (x == valor)
                return true;
        return false;
    }
}
