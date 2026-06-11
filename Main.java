/**
 * Program description.
 * @author Jackson Loeffler
 */
public class Main
{
	public static void main(String[] args)
	{
		//DECLARATION + INITIALIZATION SECTION
		String Surname = "SPECIMEN";
		String GivenName = "TEST V";
		String USCIS = "000-000-725";
		String category = "C09";
		String card = "SRC0000000725";
		String countryofbirth = "Ethiopia";
		String TermsandConditions = "None";
		String dateofbirth = "01 Jan 1920";
		String Sex = "M";
		String validfrom = "01/01/80";
		String cardexpires = "05/10/11";

		//INPUT SECTION
		// N/A
		
		//CALCULATION SECTION
		
		//OUTPUT SECTION
		System.out.println("╔══════════════════════════════════════════════════════════════════════");
		System.out.println("║         UNITED STATES OF AMERICA");
		System.out.println("║                                  EMPLOYMENT AUTHORIZATION CARD");
		System.out.println("║                       Surname");
		System.out.println("║                       "+Surname );
		System.out.println("║  .----.    .----.     Given Name");
		System.out.println("║ (   ^  \\  /  ^   )    "+GivenName);
		System.out.println("║        |  |           USCIS#       Category    Card#");
		System.out.println("║       _/  \\_         "+USCIS+"     "+category+"     "  +card);
		System.out.println("║      (_    _)         Country of Birth");
		System.out.println("║   ,    `--`    ,      "+countryofbirth);
		System.out.println("║   \\'-.______.-'/      Terms and Conditions");
		System.out.println("║    \\          /       "+TermsandConditions);
		System.out.println("║     '.--..--.'        Date of Birth   Sex");
		System.out.println("║       `\"\"\"\"\"`         "+dateofbirth+"      " +Sex);
		System.out.println("║                       Valid From: "+validfrom);
		System.out.println("║                       Card Expires: "+cardexpires);
		System.out.println("║ ascii art by: jgs     NOT VALID FOR REENTRY TO U.S.");
		System.out.println("╚══════════════════════════════════════════════════════════════════════");
		//ascii art credit: http://www.oocities.org/spunk1111/bodypart.htm
	}
}