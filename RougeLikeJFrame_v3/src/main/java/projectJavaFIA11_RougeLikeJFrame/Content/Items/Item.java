package projectJavaFIA11_RougeLikeJFrame.Content.Items;

public abstract class Item {
	private static Rarety rarety = null;
	private static DamageType damageType = null;
	private int damage = 0;
	private double critchance = 0;
	private int defense = 0;
	private ArmorType armorType = null;
	
	
	
	
	
	public void setRarety(Rarety rarety) {
		this.rarety = rarety;
	}
	
	public void setDamage(int damage) {
		this.damage = damage;
	}
	
	public void setCrtichance(int critchance){
		this.critchance = critchance;
	}
	
	public void setDefense(int defense) {
		this.defense = defense;
	}
	
	public void setDamageType(DamageType type) {
		this.damageType = type;
	}
	
	public void setArmorType(ArmorType type) {
		this.armorType = type;
	}
	
	public Rarety getRarety() {
		return rarety;
	}
	public int getDamage() {
		return damage;
	}
	public DamageType getDamageType() {
		return damageType;
	}
	public ArmorType getArmorType() {
		return armorType;
	}
}