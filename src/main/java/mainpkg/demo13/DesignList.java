package mainpkg.demo13;

public class DesignList {
    int desingCode;
    String color;
    String fileType;

    public DesignList(int desingCode, String color, String fileType) {
        this.desingCode = desingCode;
        this.color = color;
        this.fileType = fileType;

    }

    public int getDesingCode() {
        return desingCode;
    }

    public void setDesingCode(int desingCode) {
        this.desingCode = desingCode;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    @Override
    public String toString() {
        return "DesignList{" +
                "desingCode=" + desingCode +
                ", color='" + color + '\'' +
                ", fileType='" + fileType + '\'' +
                '}';
    }
}
