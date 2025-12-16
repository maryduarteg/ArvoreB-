public class Nodo {
    private int vInfo[] = new int[Arvore.M];
    private Nodo vLig[] = new Nodo[Arvore.M + 1];
    private int tl;
    private Nodo ant;
    private Nodo prox;

    public Nodo() {
        this.vInfo = new int[(int) Arvore.M];
        this.vLig = new Nodo[(int) Arvore.M + 1];
        this.ant = prox = null;
        this.tl = 0;
    }

    public Nodo(int info) {
        this.vInfo[0] = info;
        this.tl = 1;
    }

    public int getVInfo(int pos) {
        return vInfo[pos];
    }

    public void setVInfo(int pos, int info) {
        this.vInfo[pos] = info;
    }

    public Nodo getVLig(int pos) {
        return vLig[pos];
    }

    public void setVLig(int pos, Nodo no) {
        this.vLig[pos] = no;
    }

    public int getTl() {
        return tl;
    }

    public void setTl(int tl) {
        this.tl = tl;
    }

    public Nodo getAnt() {
        return ant;
    }

    public void setAnt(Nodo ant) {
        this.ant = ant;
    }

    public Nodo getProx() {
        return prox;
    }

    public void setProx(Nodo prox) {
        this.prox = prox;
    }

    public void remanejarIns(int pos) {
        this.vLig[tl + 1] = this.vLig[tl];
        for (int i = tl; i > pos; i--) {
            vInfo[i] = vInfo[i - 1];
            vLig[i] = vLig[i - 1];
        }
    }

    public int procurarPosicao(int info) {
        int pos = 0;
        while (pos < tl && info > vInfo[pos]) {
            pos++;
        }
        return pos;
    }
}
