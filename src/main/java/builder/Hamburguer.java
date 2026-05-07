package builder;

public class Hamburguer {

    private String pao;
    private String carne;
    private boolean queijo;
    private boolean bacon;
    private boolean molhoEspecial;

    public void setPao(String pao) {
        this.pao = pao;
    }

    public void setCarne(String carne) {
        this.carne = carne;
    }

    public void setQueijo(boolean queijo) {
        this.queijo = queijo;
    }

    public void setBacon(boolean bacon) {
        this.bacon = bacon;
    }

    public void setMolhoEspecial(boolean molhoEspecial) {
        this.molhoEspecial = molhoEspecial;
    }

    @Override
    public String toString() {
        return "Hamburguer {" +
                "pao='" + pao + '\'' +
                ", carne='" + carne + '\'' +
                ", queijo=" + queijo +
                ", bacon=" + bacon +
                ", molhoEspecial=" + molhoEspecial +
                '}';
    }
}