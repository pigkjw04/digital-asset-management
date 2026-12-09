public class Asset {
    private int assetNumber;
    private String name;
    private String type;

    public Asset(int assetNumber, String name, String type) {
        this.assetNumber = assetNumber;
        this.name = name;
        this.type = type;
    }

    public void showInfo() {
        System.out.println("자산 번호: " + assetNumber);
        System.out.println("자산 이름: " + name);
        System.out.println("자산 종류: " + type);
    }
}
