package me.gorgeousone.paintball.kit;

import me.gorgeousone.paintball.team.PbTeam;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.Collection;
import java.util.UUID;

/**
 * Class for the machine gun kit, which is a full-automatic gun with limited magazine that slowly reloads over time.
 * Accuracy drops with longer use.
 */
public class PaintBucketKit extends AbstractKit {
	public PaintBucketKit(JavaPlugin plugin) {
		super(KitType.PAINTBUKKET, (float)0.4, 16, 1.5f, .5f,3, 6,2,18,Sound.ENTITY_CHICKEN_EGG, 2f, 1.75f);
	}

	@Override
	public void prepPlayer(Player player) {
		super.prepPlayer(player);
			player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 99999, 0, false, false, false));
	}

	@Override
	public boolean useUltimateSkill(Player player, PbTeam team, Collection<Player> gamePlayers) {
		if (!super.useUltimateSkill(player, team, gamePlayers)) return false;

		UUID playerId = player.getUniqueId();
		setUsingUltimate(playerId, false);

		player.spigot().sendMessage(
				net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
				new net.md_5.bungee.api.chat.TextComponent("§a终极技能生效中 §7- §c万箭齐发!")
		);

		ShotOptions options = new ShotOptions();
		options.bulletCount = 100;
		options.bulletSpeed = 2F;
		options.customFacing = new Vector(0,1,0);
		options.ignoreCooldown = true;
		options.bulletDmg = 0.1F;
		options.bulletMaxDist = 300F;
		options.bulletSpread = .2F;
		options.bulletBlockCount = 4;
		super.launchShot(player,team,gamePlayers,options);

		return true;
	}
}
