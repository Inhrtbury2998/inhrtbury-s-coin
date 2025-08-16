package inhrtburyscoin.by.inhrtbury.datagen;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import inhrtburyscoin.by.inhrtbury.InhrtburysCoinMod;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import java.util.List;
import java.util.Set;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, modid = InhrtburysCoinMod.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        // 注册方块战利品表生成器
        generator.addProvider(event.includeServer(), new ModBlockLootTablesProvider(packOutput));
        generator.addProvider(event.includeServer(), new ModRecipeProvider(generator.getPackOutput()));
    }

    // 战利品表生成器包装类
    public static class ModBlockLootTablesProvider extends LootTableProvider {
        public ModBlockLootTablesProvider(PackOutput output) {
            super(output, Set.of(),
                    List.of(new SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK)));
        }
    }
}