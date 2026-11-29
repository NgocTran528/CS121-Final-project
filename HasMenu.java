// Interface for anything that shows a menu and runs it.
// It also holds one Scanner that everybody shares so the classes don't fight over

import java.util.Scanner;

public interface HasMenu {
	Scanner input = new Scanner(System.in);

	public int menu();
	public void start();
} // end HasMenu
