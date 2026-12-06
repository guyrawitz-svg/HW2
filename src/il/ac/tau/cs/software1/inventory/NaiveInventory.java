package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored
	private Collectible[] inv;
	private int itemcount;
	Collectible[] a = new Collectible[INITIAL_CAPACITY];
	int b = 0;

	public NaiveInventory() {
		this.inv = new Collectible[INITIAL_CAPACITY];
		this.itemcount = 0;
		
	}

	@Override
	public void collect(Collectible collectible) {
		this.inv[this.itemcount]=collectible;
		this.itemcount++;
		if (this.itemcount==this.inv.length){
			Collectible[] inv2 = new Collectible[2*this.inv.length];
			for (int i=0; i<this.inv.length;i++){
				inv2[i]=this.inv[i];
			}
		this.inv = inv2;
		}
	}

	@Override
	public float getTotalWeight() {
		float total = 0;
		for (int i = 0; i<this.inv.length;i++){
			total = total + this.inv[i].getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return this.itemcount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		// TODO: implement
		return this.inv;
	}
}
