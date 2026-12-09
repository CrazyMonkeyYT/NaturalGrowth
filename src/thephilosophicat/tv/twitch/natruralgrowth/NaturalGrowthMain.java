package thephilosophicat.tv.twitch.NatruralGrowth;
/*
 * Author MuffinTeck
 * 
 * main class for NaturalGrowth 
 *
 * NaturalGrowth causes dropped plants to plant themselves on the ground instead of despawning.
 * This plugin works with all saplings including large trees, flowers, crops, fungi and mushrooms.
 * 
 * registers natural growth as a plugin and links all corresponding class files
 * 
 */


import java.util.ArrayList;
import java.util.List;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;



public class NaturalGrowthMain extends JavaPlugin {
	public FileConfiguration config = getConfig();
	
  // Fired when plugin is first enabled
    @Override
    public void onEnable() {
    	// registers commands 
        this.getCommand("doPlaceDespawn").setExecutor(new DoPlaceDespawn());
        this.getCommand("doPlaceCrops").setExecutor(new DoPlaceCrops());
        this.getCommand("do2x2Placement").setExecutor(new Do2x2Placement());
        this.getCommand("doPlaceDespawn").setTabCompleter(new TabCompleation());
        this.getCommand("doPlaceCrops").setTabCompleter(new TabCompleation());
        this.getCommand("do2x2Placement").setTabCompleter(new TabCompleation());

    	//sets the default config file 
    	String[] itemDrops ={"ACACIA_SAPLING","ALLIUM","AZALEA","AZURE_BLUET","BAMBOO","BIRCH_SAPLING","BLUE_ORCHID","BROWN_MUSHROOM",
    			"BUSH","CACTUS","CACTUS_FLOWER","CHERRY_SAPLING","CLOSED_EYEBLOSSOM","CORNFLOWER","CRIMSON_FUNGUS","CRIMSON_ROOTS",
    			"DANDELION","DARK_OAK_SAPLING","DEAD_BUSH","FERN","FIREFLY_BUSH","FLOWERING_AZALEA","GOLDEN_DANDELION","JUNGLE_SAPLING",
    			"LARGE_FERN","LEAF_LITTER","LILAC","LILY_OF_THE_VALLEY","MANGROVE_PROPAGULE","NETHER_SPROUTS","OAK_SAPLING","OPEN_EYEBLOSSOM",
    			"ORANGE_TULIP","OXEYE_DAISY","PALE_OAK_SAPLING","PEONY","PINK_PETALS","PINK_TULIP","PITCHER_PLANT","POPLAR_SAPLING","POPPY",
    			"RED_MUSHROOM","RED_SHRUB","RED_TULIP","ROSE_BUSH","SHELF_MUSHROOM","SHORT_DRY_GRASS","SHORT_GRASS","SPRUCE_SAPLING","SUGAR_CANE",
    			"SUNFLOWER","SWEET_BERRIES","TALL_DRY_GRASS","TALL_GRASS","TORCHFLOWER","WARPED_FUNGUS","WARPED_ROOTS","WHITE_TULIP","WILDFLOWERS",
    			"WITHER_ROSE"};
    	List<String> itemDespawnList = sArrayToList(itemDrops);
    	String[] crops = {"BEETROOT_SEEDS:BEETROOTS","CARROT:CARROTS","MELON_SEEDS:MELON_STEM","PITCHER_POD:PITCHER_CROP","POTATO:POTATOES",
    			"PUMPKIN_SEEDS:PUMPKIN_STEM","TORCHFLOWER_SEEDS:TORCHFLOWER_CROP","WHEAT_SEEDS:WHEAT"};
    	List<String> cropDespawnList = sArrayToList(crops);
    	String[] item2x2  = {"spruce", "dark_oak", "jungle"};
    	List<String> placeItem2x2 = sArrayToList(item2x2);
    	config.addDefault("doPlaceDespawn", true);
    	config.addDefault("itemDespawnList", itemDespawnList);
    	config.addDefault("doPlaceCrops", true);
    	config.addDefault("cropDespawnList", cropDespawnList);
    	config.addDefault("do2x2Placement", true);
    	config.addDefault("item2x2List", placeItem2x2);
 
    	config.options().copyDefaults(true);
        saveConfig();
        // registers sapling listener
    	getServer().getPluginManager().registerEvents(new SapplingListener(),this);
    	


    }
//    public static NaturalGrowthMain getInstance(){
//        return instance;
//    }
    public List<String> sArrayToList(String[] sArray){
    	List<String> sList =new ArrayList<String>();
    	for(String i : sArray) {
    		sList.add(i);
    		} 
    	return sList;
    }

    
    // Fired when plugin is disabled
    @Override
    public void onDisable() {
    }
}