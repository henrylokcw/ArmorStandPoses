package com.chiwai.armorstandposes;

import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.EulerAngle;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;

public class ArmorStandPoses extends JavaPlugin implements Listener {

    private NamespacedKey poseKey;

    // Classic Bedrock poses (approximate values used by most parity mods/datapacks)
    private static final PoseData[] POSES = {
            // 0 - Default
            new PoseData("Default",
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-10), 0, Math.toRadians(-10)),
                    new EulerAngle(Math.toRadians(-15), 0, Math.toRadians(10)),
                    new EulerAngle(Math.toRadians(-1), 0, Math.toRadians(-1)),
                    new EulerAngle(Math.toRadians(1), 0, Math.toRadians(1))),

            // 1 - No Pose
            new PoseData("No Pose",
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0)),

            // 2 - Solemn
            new PoseData("Solemn",
                    new EulerAngle(Math.toRadians(15), 0, 0),
                    new EulerAngle(0, 0, Math.toRadians(2)),
                    new EulerAngle(Math.toRadians(-30), Math.toRadians(15), Math.toRadians(15)),
                    new EulerAngle(Math.toRadians(-60), Math.toRadians(-20), Math.toRadians(-10)),
                    new EulerAngle(Math.toRadians(-1), 0, Math.toRadians(-1)),
                    new EulerAngle(Math.toRadians(1), 0, Math.toRadians(1))),

            // 3 - Athena
            new PoseData("Athena",
                    new EulerAngle(Math.toRadians(-5), 0, 0),
                    new EulerAngle(0, 0, Math.toRadians(2)),
                    new EulerAngle(Math.toRadians(10), 0, Math.toRadians(-5)),
                    new EulerAngle(Math.toRadians(-60), Math.toRadians(20), Math.toRadians(-10)),
                    new EulerAngle(Math.toRadians(-3), Math.toRadians(-3), Math.toRadians(-3)),
                    new EulerAngle(Math.toRadians(3), Math.toRadians(3), Math.toRadians(3))),

            // 4 - Brandish
            new PoseData("Brandish",
                    new EulerAngle(Math.toRadians(-15), 0, 0),
                    new EulerAngle(0, 0, Math.toRadians(-2)),
                    new EulerAngle(Math.toRadians(20), 0, Math.toRadians(-10)),
                    new EulerAngle(Math.toRadians(-110), Math.toRadians(50), 0),
                    new EulerAngle(Math.toRadians(5), Math.toRadians(-3), Math.toRadians(-3)),
                    new EulerAngle(Math.toRadians(-5), Math.toRadians(3), Math.toRadians(3))),

            // 5 - Honor
            new PoseData("Honor",
                    new EulerAngle(Math.toRadians(-15), 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-110), Math.toRadians(35), 0),
                    new EulerAngle(Math.toRadians(-110), Math.toRadians(-35), 0),
                    new EulerAngle(Math.toRadians(5), Math.toRadians(-3), Math.toRadians(-3)),
                    new EulerAngle(Math.toRadians(-5), Math.toRadians(3), Math.toRadians(3))),

            // 6 - Entertain
            new PoseData("Entertain",
                    new EulerAngle(Math.toRadians(-15), 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-110), Math.toRadians(-35), 0),
                    new EulerAngle(Math.toRadians(-110), Math.toRadians(35), 0),
                    new EulerAngle(Math.toRadians(5), Math.toRadians(-3), Math.toRadians(-3)),
                    new EulerAngle(Math.toRadians(-5), Math.toRadians(3), Math.toRadians(3))),

            // 7 - Salute
            new PoseData("Salute",
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-70), Math.toRadians(-40), 0),
                    new EulerAngle(Math.toRadians(-70), Math.toRadians(40), 0),
                    new EulerAngle(Math.toRadians(-1), 0, Math.toRadians(-1)),
                    new EulerAngle(Math.toRadians(1), 0, Math.toRadians(1))),

            // 8 - Riposte
            new PoseData("Riposte",
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-90), Math.toRadians(5), 0),
                    new EulerAngle(Math.toRadians(-90), Math.toRadians(-5), 0),
                    new EulerAngle(Math.toRadians(-1), 0, Math.toRadians(-1)),
                    new EulerAngle(Math.toRadians(1), 0, Math.toRadians(1))),

            // 9 - Zombie
            new PoseData("Zombie",
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-100), 0, 0),
                    new EulerAngle(Math.toRadians(-100), 0, 0),
                    new EulerAngle(Math.toRadians(-1), 0, Math.toRadians(-1)),
                    new EulerAngle(Math.toRadians(1), 0, Math.toRadians(1))),

            // 10 - Cancan A
            new PoseData("Cancan A",
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-90), Math.toRadians(20), 0),
                    new EulerAngle(Math.toRadians(-90), Math.toRadians(-20), 0),
                    new EulerAngle(Math.toRadians(-90), 0, 0),
                    new EulerAngle(Math.toRadians(90), 0, 0)),

            // 11 - Cancan B
            new PoseData("Cancan B",
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-90), Math.toRadians(-20), 0),
                    new EulerAngle(Math.toRadians(-90), Math.toRadians(20), 0),
                    new EulerAngle(Math.toRadians(90), 0, 0),
                    new EulerAngle(Math.toRadians(-90), 0, 0)),

            // 12 - Hero
            new PoseData("Hero",
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(0, 0, 0),
                    new EulerAngle(Math.toRadians(-110), Math.toRadians(30), 0),
                    new EulerAngle(Math.toRadians(-110), Math.toRadians(-30), 0),
                    new EulerAngle(Math.toRadians(-1), 0, Math.toRadians(-1)),
                    new EulerAngle(Math.toRadians(1), 0, Math.toRadians(1)))
    };

    @Override
    public void onEnable() {
        poseKey = new NamespacedKey(this, "pose_index");
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("ArmorStandPoses enabled - sneak + right-click armor stands to cycle poses!");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onArmorStandSpawn(EntitySpawnEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof ArmorStand stand) {
            // Skip marker or invisible stands (e.g. holograms/NPCs from other plugins)
            if (stand.isMarker() || !stand.isVisible()) return;
            // Give arms by default (Bedrock parity)
            stand.setArms(true);
            // Start at default pose
            applyPose(stand, 0);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onInteract(PlayerInteractAtEntityEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;
        if (!(event.getRightClicked() instanceof ArmorStand stand)) return;
        if (stand.isMarker()) return;

        Player player = event.getPlayer();
        if (!player.isSneaking()) return;
        if (!player.hasPermission("armorstandposes.use")) return;

        // Cancel so items don't get placed while posing
        event.setCancelled(true);

        int current = getPoseIndex(stand);
        int next = (current + 1) % POSES.length;
        applyPose(stand, next);
        setPoseIndex(stand, next);

        PoseData pose = POSES[next];
        player.sendMessage("Pose: " + pose.name);
    }

    private int getPoseIndex(ArmorStand stand) {
        Integer stored = stand.getPersistentDataContainer().get(poseKey, PersistentDataType.INTEGER);
        return stored != null ? stored : 0;
    }

    private void setPoseIndex(ArmorStand stand, int index) {
        stand.getPersistentDataContainer().set(poseKey, PersistentDataType.INTEGER, index);
    }

    private void applyPose(ArmorStand stand, int index) {
        if (index < 0 || index >= POSES.length) index = 0;
        PoseData p = POSES[index];

        stand.setHeadPose(p.head);
        stand.setBodyPose(p.body);
        stand.setLeftArmPose(p.leftArm);
        stand.setRightArmPose(p.rightArm);
        stand.setLeftLegPose(p.leftLeg);
        stand.setRightLegPose(p.rightLeg);
        stand.setArms(true); // ensure arms stay visible
    }

    private static class PoseData {
        final String name;
        final EulerAngle head;
        final EulerAngle body;
        final EulerAngle leftArm;
        final EulerAngle rightArm;
        final EulerAngle leftLeg;
        final EulerAngle rightLeg;

        PoseData(String name, EulerAngle head, EulerAngle body,
                 EulerAngle leftArm, EulerAngle rightArm,
                 EulerAngle leftLeg, EulerAngle rightLeg) {
            this.name = name;
            this.head = head;
            this.body = body;
            this.leftArm = leftArm;
            this.rightArm = rightArm;
            this.leftLeg = leftLeg;
            this.rightLeg = rightLeg;
        }
    }
}
