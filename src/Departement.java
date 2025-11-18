public class Departement {
    private int id;
    private String nomDepartement;
    private int nombreEmployes;
    public Departement(){
        this.id=0;
        this.nomDepartement ="";
        this.nombreEmployes=0;
    }
    public Departement(int id,String nomDepartement,int nombreEmployes){
        this.id =id;
        this.nomDepartement=nomDepartement;
        this.nombreEmployes=nombreEmployes;
    }
    public int getId() {
        return id;
    }
    public String getNomDepartement() {
        return nomDepartement;
    }
    public int getNombreEmployes() {
        return nombreEmployes;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }
    public void setNombreEmployes(int nombreEmployes) {
        this.nombreEmployes = nombreEmployes;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Departement other = (Departement) obj;
        return this.id == other.id &&
                this.nomDepartement.equals(other.nomDepartement);
    }
    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + (nomDepartement != null ? nomDepartement.hashCode() : 0);
        return result;
    }
    @Override
    public String toString() {
        return "Departement{" + "id=" + id + ", nomDepartement='" + nomDepartement + '\'' + ", nombreEmployes=" + nombreEmployes + '}';
    }


}
