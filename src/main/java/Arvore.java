public class Arvore {
    public static int M;
    Nodo raiz;

    public Arvore(int M) {
        this.M = M;
        raiz = null;
    }

    public void inserir(int info) {
        int pos, paipos;
        Nodo Folha, Pai, IrmaE = null, IrmaD = null;
        if (raiz == null) {
            raiz = new Nodo(info);
        } else {
            Folha = localizarFolha(info);
            pos = Folha.procurarPosicao(info);
            Folha.remanejarIns(pos);
            Folha.setVInfo(pos, info);
            Folha.setTl(Folha.getTl() + 1);

            if (Folha.getTl() == M) {
                Pai = localizarPai(Folha, info);
                paipos = Pai.procurarPosicao(info);
                if (paipos > 0) {
                    IrmaE = Pai.getVLig(paipos - 1);
                }
                if (paipos < Pai.getTl()) {
                    IrmaD = Pai.getVLig(paipos + 1);
                }
                split(Folha, Pai, IrmaE, IrmaD);
            }
        }
    }


    public void split(Nodo Folha, Nodo Pai, Nodo IrmaE, Nodo IrmaD) {
        int meio=0, pos=0;
        Nodo cx1, cx2;
        cx1 = new Nodo();
        cx2 = new Nodo();


        if (Folha.getVLig(0) == null)
        {
            meio = Math.round((float) (M - 1) / 2);
            for (int i = 0; i < meio; i++)
            {
                cx1.setVInfo(i, Folha.getVInfo(i));
                cx1.setVLig(i, Folha.getVLig(i));
            }
            cx1.setVLig(meio, Folha.getVLig(meio));
            cx1.setTl(meio);
            for (int i = meio; i < Folha.getTl(); i++)
            {
                cx2.setVInfo(i - meio, Folha.getVInfo(i));
                cx2.setVLig(i - meio, Folha.getVLig(i));
            }
            cx2.setVLig(Folha.getTl() - meio, Folha.getVLig(Folha.getTl()));
            cx2.setTl(Folha.getTl() - meio);
            cx1.setProx(cx2);
            cx2.setAnt(cx1);
            if (Folha == Pai)
            {
                Folha.setVInfo(0, cx2.getVInfo(0));
                Folha.setTl(1);
                Folha.setVLig(0, cx1);
                Folha.setVLig(1, cx2);
            }
            else
            {
                pos = Pai.procurarPosicao(cx2.getVInfo(0));
                Pai.remanejarIns(pos);
                Pai.setVInfo(pos, cx2.getVInfo(0));
                Pai.setTl(Pai.getTl() + 1);
                Pai.setVLig(pos, cx1);
                Pai.setVLig(pos + 1, cx2);

                // liga cx1 com IrmaE
                if (IrmaE != null) {
                    IrmaE.setProx(cx1);
                    cx1.setAnt(IrmaE);
                }

            // herda ligações da folha antiga
                cx1.setAnt(Folha.getAnt());
                cx2.setProx(Folha.getProx());

            // liga cx1 para cx2
                cx1.setProx(cx2);
                cx2.setAnt(cx1);

            // ajusta quem apontava pra folha antiga
                if (Folha.getAnt() != null)
                    Folha.getAnt().setProx(cx1);

                if (Folha.getProx() != null)
                    Folha.getProx().setAnt(cx2);
            }
        }
        else
        {
            meio = (int) (M / 2) - 1;
            for (int i = 0; i < meio; i++)
            {
                cx1.setVInfo(i, Folha.getVInfo(i));
                cx1.setVLig(i, Folha.getVLig(i));
            }
            cx1.setVLig(meio, Folha.getVLig(meio));
            cx1.setTl(meio);
            for (int i = meio; i < Folha.getTl() - 1; i++)
            {
                cx2.setVInfo(i - meio, Folha.getVInfo(i + 1));
                cx2.setVLig(i - meio, Folha.getVLig(i + 1));
            }
            cx2.setVLig(Folha.getTl() - (meio + 1), Folha.getVLig(Folha.getTl()));
            cx2.setTl(Folha.getTl() - (meio + 1));

            Folha.setVInfo(0, Folha.getVInfo(meio));
            Folha.setTl(1);
            Folha.setVLig(0, cx1);
            Folha.setVLig(1, cx2);
        }
        if (Pai.getTl() == M)
        {
            Folha = Pai;
            Pai = localizarPai(Folha, Folha.getVInfo(0));
            pos = Pai.procurarPosicao(Folha.getVInfo(M - 1));
            if (pos > 0)
                IrmaE = Pai.getVLig(pos - 1);

            if (pos < Pai.getTl())
                IrmaD = Pai.getVLig(pos + 1);

            split(Folha, Pai, IrmaE, IrmaD);
        }
    }

    private Nodo localizarPai(Nodo folha, int info) {
        Nodo aux = raiz;
        Nodo pai = aux;

        while (aux != folha) {
            int i = 0;
            while (i < aux.getTl() && info > aux.getVInfo(i)) {
                i++;
            }
            pai = aux;
            aux = aux.getVLig(i);
        }
        return pai;
    }

    private Nodo localizarFolha(int info) {
        Nodo no = raiz;

        while (no.getVLig(0) != null) {
            int i = 0;
            while (i < no.getTl() && info > no.getVInfo(i)) {
                i++;
            }
            no = no.getVLig(i);
        }
        return no;
    }


    public void inOrdem()
    {
        inOrdem(this.raiz);
    }

    private void inOrdem(Nodo raiz) {
        int i;
        if (raiz != null) {
            for (i = 0; i < raiz.getTl(); i++) {
                inOrdem(raiz.getVLig(i));
                System.out.println(raiz.getVInfo(i));
            }
            inOrdem(raiz.getVLig(i));
        }
    }

    public void exibirfolhas()
    {
        Nodo atual = raiz;
        int tl;
        while(atual.getVLig(0) != null)
            atual = atual.getVLig(0);

        while(atual != null)
        {
            tl = 0;
            while(tl < atual.getTl())
            {
                System.out.print(atual.getVInfo(tl)+" - ");
                tl++;
            }
            System.out.println("");
            atual = atual.getProx();
        }

    }

    public void excluir(int info) {
        Nodo folha = localizarFolha(info);
        if (folha != null) {
            int pos = folha.procurarPosicao(info);
            if (pos < folha.getTl() && folha.getVInfo(pos) == info) {
                for (int i = pos; i < folha.getTl() - 1; i++) {
                    folha.setVInfo(i, folha.getVInfo(i + 1));
                }
                folha.setTl(folha.getTl() - 1);

                if (folha != raiz && folha.getTl() < Math.round((M - 1) / 2.0)) {
                    Nodo pai = localizarPai(raiz, folha.getVInfo(0));
                    redistribuiOuConcatena(folha, pai);
                }

                atualizarChavePai(raiz, folha);
            }
        } else
            System.out.println("Info: " + info);

    }

    private void redistribuiOuConcatena(Nodo folha, Nodo pai) {
        int posPai = 0;
        Nodo IrmaE, IrmaD;

        while (posPai <= pai.getTl() && pai.getVLig(posPai) != folha)
            posPai++;

        if(posPai > 0)
            IrmaE = pai.getVLig(posPai - 1);
        else IrmaE = null;
        if(posPai > 0)
            IrmaD = pai.getVLig(posPai + 1);
        else IrmaD = null;


        // Redistribuição com irmão esquerdo
        if (IrmaE != null && IrmaE.getTl() > Math.ceil((M - 1) / 2.0)) {
            // Desloca para a direita na folha
            for (int i = folha.getTl(); i > 0; i--) {
                folha.setVInfo(i, folha.getVInfo(i - 1));
            }
            folha.setVInfo(0, IrmaE.getVInfo(IrmaE.getTl() - 1));
            folha.setTl(folha.getTl() + 1);
            IrmaE.setTl(IrmaE.getTl() - 1);
            pai.setVInfo(posPai - 1, folha.getVInfo(0));
        }

        // Redistribuição com irmão direito
        else if (IrmaD != null && IrmaD.getTl() > Math.round((M - 1) / 2.0)) {
            folha.setVInfo(folha.getTl(), IrmaD.getVInfo(0));
            folha.setTl(folha.getTl() + 1);

            // Desloca para a esquerda no irmão direito
            for (int i = 0; i < IrmaD.getTl() - 1; i++) {
                IrmaD.setVInfo(i, IrmaD.getVInfo(i + 1));
            }
            IrmaD.setTl(IrmaD.getTl() - 1);

            // Atualiza chave no pai (ATENÇÃO — aqui estava errado antes!)
            pai.setVInfo(posPai, IrmaD.getVInfo(0));
        }

        // Concatenação
        else if (IrmaE != null) {
            // Concatena folha na esquerda
            for (int i = 0; i < folha.getTl(); i++) {
                IrmaE.setVInfo(IrmaE.getTl() + i, folha.getVInfo(i));
            }
            IrmaE.setTl(IrmaE.getTl() + folha.getTl());
            IrmaE.setProx(folha.getProx());
            if (folha.getProx() != null)
                folha.getProx().setAnt(IrmaE);

            // Remove ponteiro do pai
            for (int i = posPai - 1; i < pai.getTl() - 1; i++) {
                pai.setVInfo(i, pai.getVInfo(i + 1));
                pai.setVLig(i + 1, pai.getVLig(i + 2));
            }
            pai.setTl(pai.getTl() - 1);

            if (pai == raiz && pai.getTl() == 0)
                raiz = IrmaE;
        } else if (IrmaD != null) {
            for (int i = 0; i < IrmaD.getTl(); i++) {
                folha.setVInfo(folha.getTl() + i, IrmaD.getVInfo(i));
            }
            folha.setTl(folha.getTl() + IrmaD.getTl());
            folha.setProx(IrmaD.getProx());
            if (IrmaD.getProx() != null)
                IrmaD.getProx().setAnt(folha);

            // Remove ponteiro e chave do pai
            for (int i = posPai; i < pai.getTl() - 1; i++) {
                pai.setVInfo(i, pai.getVInfo(i + 1));
                pai.setVLig(i + 1, pai.getVLig(i + 2));
            }
            pai.setTl(pai.getTl() - 1);

            // Se o pai virou raiz vazia
            if (pai == raiz && pai.getTl() == 0)
                raiz = folha;
        }
    }

    private void atualizarChavePai(Nodo no, Nodo folha) {

        if (no != null)
        {
            boolean flag = true;
            for (int i = 0; i <= no.getTl() && flag; i++) {

                Nodo filho = no.getVLig(i);

                if (filho == folha) {
                    if (i > 0) {
                        no.setVInfo(i - 1, folha.getVInfo(0));
                    }
                    flag = false;
                } else {
                    atualizarChavePai(filho, folha);  // só entra se filho != null
                }
            }
        }
    }


}
