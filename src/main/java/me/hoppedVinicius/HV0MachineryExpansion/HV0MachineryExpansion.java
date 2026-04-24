package me.hoppedVinicius.HV0MachineryExpansion;

import me.hoppedVinicius.HV0MachineryExpansion.Groups.HopedsMachineryXItemGroup;

import org.bukkit.plugin.java.JavaPlugin;
import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon;



public class HV0MachineryExpansion extends JavaPlugin implements SlimefunAddon {

    @Override
    public void onEnable() {
        try {
            HopedsMachineryXItemGroup.setup(this);



            getLogger().info("§a[MysticalExpansion] Plugin habilitado com sucesso!");

        } catch (Exception e) {
            getLogger().severe("§c[MysticalExpansion] Erro no carregamento: " + e.getMessage());
            e.printStackTrace();
        }

    }

    @Override
    public void onDisable() {
        // Logic for disabling the plugin...
    }

    @Override
    public String getBugTrackerURL() {
        // You can return a link to your Bug Tracker instead of null here
        return null;
    }

    @Override
    public JavaPlugin getJavaPlugin() {
        /*
         * You will need to return a reference to your Plugin here.
         * If you are using your main class for this, simply return "this".
         */
        return this;
    }

}
