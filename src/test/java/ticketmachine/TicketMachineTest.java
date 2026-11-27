package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void initialiserMachine() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// S1 : vérifie que le prix correspond à celui fourni à la création.
	void prixEstCorrectementInitialise() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : vérifie que les sommes insérées s'ajoutent au solde.
	void insererArgentMetAJourSolde() {
		machine.insertMoney(10);
		machine.insertMoney(20);
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	// S3 : vérifie qu'un solde insuffisant empêche l'impression sans modifier les montants.
	void ticketNestPasImprimeSiSoldeInsuffisant() {
		machine.insertMoney(PRICE - 1);

		assertFalse(machine.printTicket());
		assertEquals(PRICE - 1, machine.getBalance());
		assertEquals(0, machine.getTotal());
	}

	@Test
	// S4 : vérifie que l'impression réussit lorsque le solde couvre le prix.
	void ticketEstImprimeSiSoldeSuffisant() {
		machine.insertMoney(PRICE);

		assertTrue(machine.printTicket());
	}

	@Test
	// S5 : vérifie que l'impression déduit le prix du solde et conserve l'excédent.
	void impressionDeduitPrixDuSolde() {
		machine.insertMoney(PRICE + 20);

		machine.printTicket();

		assertEquals(20, machine.getBalance());
	}

	@Test
	// S6 : vérifie que seul le prix des tickets imprimés est ajouté au total collecté.
	void totalCollecteAugmenteSeulementApresImpression() {
		machine.insertMoney(2 * PRICE);
		assertEquals(0, machine.getTotal());

		assertTrue(machine.printTicket());
		assertEquals(PRICE, machine.getTotal());
		assertTrue(machine.printTicket());

		assertEquals(2 * PRICE, machine.getTotal());
	}

	@Test
	// S7 : vérifie que le remboursement retourne toute la somme présente dans le solde.
	void remboursementRetourneMontantInsere() {
		machine.insertMoney(30);
		machine.insertMoney(20);

		assertEquals(50, machine.refund());
	}

	@Test
	// S8 : vérifie que le solde est remis à zéro après le remboursement.
	void remboursementRemetSoldeAZero() {
		machine.insertMoney(30);

		machine.refund();

		assertEquals(0, machine.getBalance());
	}

	@Test
	// S9 : vérifie que l'insertion d'un montant négatif est rejetée.
	void montantNegatifEstRefuse() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-1));
		assertEquals(0, machine.getBalance());
	}

	@Test
	// S10 : vérifie qu'une machine refuse un prix de ticket nul ou négatif.
	void prixNonPositifEstRefuse() {
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(0));
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1));
	}
}
