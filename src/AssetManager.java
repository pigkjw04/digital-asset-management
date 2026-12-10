import java.util.ArrayList;

public class AssetManager {
    private ArrayList<Asset> assets = new ArrayList<>();

    public void addAsset(Asset asset) {
        assets.add(asset);
    }

    public void showAllAssets() {
        for (Asset asset : assets) {
            asset.showInfo();
            System.out.println();
        }
    }
}
