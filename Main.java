import java.nio.file.*;
import java.util.*;

public class Main {

static Scanner skaner = new Scanner(System.in);
static String poslRez = "";
static ArrayList<String> istoriya = new ArrayList<>();

public static void main(String[] args) {
int vybor = -1;
while (vybor != 0) {
menyu();
vybor = chitatChislo("Choose an option: ");
switch (vybor) {
case 1: tsezarShifr(); break;
case 2: tsezarDeshifr(); break;
case 3: vizhenerShifr(); break;
case 4: vizhenerDeshifr(); break;
case 5: rot13(); break;
case 6: atbashMenyu(); break;
case 7: perebor(); break;
case 8: chastota(); break;
case 9: statistika(); break;
case 10: perevorot(); break;
case 11: sluchaynyyKlyuch(); break;
case 12: sohranit(); break;
case 13: zagruzit(); break;
case 14: pokazatIstoriyu(); break;
case 0: System.out.println("Goodbye!"); break;
default: System.out.println("Wrong option.");
}
}
}

static void menyu() {
System.out.println("\n===== ENCRYPTION / DECRYPTION =====\n"
+ "1.  Caesar - encrypt\n2.  Caesar - decrypt\n"
+ "3.  Vigenere - encrypt\n4.  Vigenere - decrypt\n"
+ "5.  ROT13\n6.  Atbash\n7.  Caesar brute force\n"
+ "8.  Letter frequency\n9.  Text statistics\n10. Reverse text\n"
+ "11. Random key\n12. Save last result to file\n"
+ "13. Load text from file\n14. History\n0.  Exit");
}

static int chitatChislo(String soobshenie) {
while (true) {
System.out.print(soobshenie);
try {
return Integer.parseInt(skaner.nextLine().trim());
} catch (NumberFormatException e) {
System.out.println("Enter a number.");
}
}
}

static String chitatTekst() {
System.out.print("Enter text (Enter = last result): ");
String tekst = skaner.nextLine();
if (tekst.isEmpty()) tekst = poslRez;
return tekst;
}

static String chitatSlovo() {
while (true) {
System.out.print("Enter keyword (letters only): ");
String slovo = skaner.nextLine().trim();
if (slovoNormalnoe(slovo)) return slovo;
System.out.println("Only English letters!");
}
}

static void pokazat(String nazvanie, String rezultat) {
poslRez = rezultat;
istoriya.add(nazvanie + ": " + rezultat);
System.out.println(nazvanie + ": " + rezultat);
}

static boolean bukvaLi(char bukva) {
return (bukva >= 'A' && bukva <= 'Z') || (bukva >= 'a' && bukva <= 'z');
}

static char sdvinut(char bukva, int sdvig) {
sdvig = sdvig % 26;
if (bukva >= 'A' && bukva <= 'Z') return (char) ((bukva - 'A' + sdvig + 26) % 26 + 'A');
if (bukva >= 'a' && bukva <= 'z') return (char) ((bukva - 'a' + sdvig + 26) % 26 + 'a');
return bukva;
}

static String tsezar(String tekst, int klyuch) {
String rezultat = "";
for (int i = 0; i < tekst.length(); i++) {
rezultat += sdvinut(tekst.charAt(i), klyuch);
}
return rezultat;
}

static void tsezarShifr() {
String tekst = chitatTekst();
int klyuch = chitatChislo("Enter key (shift): ");
pokazat("Caesar encrypted", tsezar(tekst, klyuch));
}

static void tsezarDeshifr() {
String tekst = chitatTekst();
int klyuch = chitatChislo("Enter key (shift): ");
pokazat("Caesar decrypted", tsezar(tekst, -klyuch));
}

static String vizhener(String tekst, String klyuch, boolean shifrovat) {
klyuch = klyuch.toLowerCase();
String rezultat = "";
int nomer = 0;
for (int i = 0; i < tekst.length(); i++) {
char bukva = tekst.charAt(i);
if (bukvaLi(bukva)) {
int sdvig = klyuch.charAt(nomer % klyuch.length()) - 'a';
if (!shifrovat) sdvig = -sdvig;
bukva = sdvinut(bukva, sdvig);
nomer++;
}
rezultat += bukva;
}
return rezultat;
}

static void vizhenerShifr() {
String tekst = chitatTekst();
String klyuch = chitatSlovo();
pokazat("Vigenere encrypted", vizhener(tekst, klyuch, true));
}

static void vizhenerDeshifr() {
String tekst = chitatTekst();
String klyuch = chitatSlovo();
pokazat("Vigenere decrypted", vizhener(tekst, klyuch, false));
}

static void rot13() {
pokazat("ROT13", tsezar(chitatTekst(), 13));
}

static String atbash(String tekst) {
String rezultat = "";
for (int i = 0; i < tekst.length(); i++) {
char bukva = tekst.charAt(i);
if (bukva >= 'A' && bukva <= 'Z') bukva = (char) ('Z' - (bukva - 'A'));
else if (bukva >= 'a' && bukva <= 'z') bukva = (char) ('z' - (bukva - 'a'));
rezultat += bukva;
}
return rezultat;
}

static void atbashMenyu() {
pokazat("Atbash", atbash(chitatTekst()));
}

static void perebor() {
String tekst = chitatTekst();
for (int sdvig = 1; sdvig < 26; sdvig++) {
System.out.println("Shift " + sdvig + ": " + tsezar(tekst, -sdvig));
}
istoriya.add("Brute force: " + tekst);
}

static void chastota() {
String tekst = chitatTekst().toLowerCase();
for (char bukva = 'a'; bukva <= 'z'; bukva++) {
int schet = 0;
for (int i = 0; i < tekst.length(); i++) {
if (tekst.charAt(i) == bukva) schet++;
}
if (schet > 0) System.out.println(bukva + " : " + schet);
}
}

static void statistika() {
String tekst = chitatTekst();
int bukvy = 0, glasnye = 0, cifry = 0, probely = 0;
for (int i = 0; i < tekst.length(); i++) {
char bukva = tekst.charAt(i);
if (bukvaLi(bukva)) bukvy++;
if ("aeiouAEIOU".indexOf(bukva) != -1) glasnye++;
if (Character.isDigit(bukva)) cifry++;
if (bukva == ' ') probely++;
}
int slova = 0;
if (!tekst.trim().isEmpty()) slova = tekst.trim().split("\\s+").length;
System.out.println("Length: " + tekst.length());
System.out.println("Words: " + slova);
System.out.println("Letters: " + bukvy);
System.out.println("Vowels: " + glasnye);
System.out.println("Digits: " + cifry);
System.out.println("Spaces: " + probely);
}

static void perevorot() {
String tekst = chitatTekst();
String rezultat = "";
for (int i = tekst.length() - 1; i >= 0; i--) rezultat += tekst.charAt(i);
pokazat("Reversed", rezultat);
}

static void sluchaynyyKlyuch() {
Random sluchay = new Random();
String slovo = "";
for (int i = 0; i < 6; i++) slovo += (char) ('a' + sluchay.nextInt(26));
System.out.println("Caesar key: " + (sluchay.nextInt(25) + 1));
System.out.println("Vigenere keyword: " + slovo);
}

static void sohranit() {
if (poslRez.isEmpty()) {
System.out.println("Nothing to save.");
return;
}
System.out.print("File name (for example result.txt): ");
String fayl = skaner.nextLine().trim();
try {
Files.writeString(Path.of(fayl), poslRez);
System.out.println("Saved to " + fayl);
} catch (Exception e) {
System.out.println("Error: " + e.getMessage());
}
}

static void zagruzit() {
System.out.print("File name: ");
String fayl = skaner.nextLine().trim();
try {
poslRez = Files.readString(Path.of(fayl)).trim();
System.out.println("Loaded: " + poslRez);
System.out.println("Now choose an operation and press Enter to use this text.");
} catch (Exception e) {
System.out.println("Error: " + e.getMessage());
}
}

static void pokazatIstoriyu() {
if (istoriya.isEmpty()) System.out.println("History is empty.");
for (int i = 0; i < istoriya.size(); i++) {
System.out.println((i + 1) + ". " + istoriya.get(i));
}
}

static boolean slovoNormalnoe(String slovo) {
if (slovo.isEmpty()) return false;
for (int i = 0; i < slovo.length(); i++) {
if (!bukvaLi(slovo.charAt(i))) return false;
}
return true;
}
}
