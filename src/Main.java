public class Main {
    public static void main(String[] args) {
        AssetManager manager = new AssetManager();

        manager.addAsset(new Asset(1, "노트북", "전자기기"));
        manager.addAsset(new Asset(2, "빔프로젝터", "영상기기"));

        manager.showAllAssets();
    }
}
