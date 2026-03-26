public class Senior extends Desenvolvedor {
    private float verbaLider; // verba por ser lider

    public Senior(){
        super();
    }
    public Senior(String nome, String linguagem, float salarioBase, float verbaLider){
        super(nome, linguagem, salarioBase);
        this.verbaLider = verbaLider;
    }

    public float getVerbaLider() {
        return verbaLider;
    }

    public void setVerbaLider(float verbaLider) {
        this.verbaLider = verbaLider;
    }

    @Override
    public String toString() {
        return "Senior{" +
                super.toString() +
                "verbaLider=" + verbaLider +
                "}\n\n";
    }

    // Override que HERDARAM do Desenvolvedor

    @Override
    public void codar(){
        System.out.println("Sênior definido a arquitetura do software e liderando pessoas");
    }

    // Bonus Pessoal do Senior  -> 30%
    @Override
    public float calcularBonus(){
        return super.calcularBonus() + this.salarioBase * 0.30f;
    }

}
