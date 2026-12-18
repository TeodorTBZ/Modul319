package kn04;

import java.util.Random;
import java.util.Scanner;

/**
 * Einstiegspunkt für das Text-Dungeon-Spiel „Das Verlies“.
 * Startet die Runde mit Intro, Charakterwerten und einer ersten Entscheidung.
 */
public class Programm {

    public static void main(String[] args) {
        Random zufall = new Random();
        // Eindeutiger Spielcode hilft bei späteren Spielständen oder Mehrspieler-Runden
        int spielcode = zufall.nextInt(10000);

        System.out.println("==========================================");
        System.out.println("        _____                             ");
        System.out.println("       /     \\        ___                 ");
        System.out.println("      | () () |      |   \\                ");
        System.out.println("      \\  ^  /       | + |   ___          ");
        System.out.println("        |||||        |___|  /   \\         ");
        System.out.println("        |||||   ____ |   |_|  _  |        ");
        System.out.println("   _____|||||__/    \\_____|_| |_|____    ");
        System.out.println("==========================================");
        System.out.println();
        System.out.println("            D A S   V E R L I E S         ");
        System.out.println();
        System.out.println("==========================================");
        System.out.println();
        System.out.println("Willkommen, mutige Seele...");
        System.out.println("Vor dir gähnt der Eingang zu einem uralten Verlies.");
        System.out.println("Kalte Luft weht dir entgegen, und aus der Tiefe");
        System.out.println("hörst du ein leises, dunkles Knurren.");
        System.out.println();
        System.out.println("Raum für Raum, Monster für Monster, Schatz für Schatz");
        System.out.println("wirst du hinabsteigen. Nicht alle kehren zurück.");
        System.out.println();
        System.out.println("Dein Spielcode: " + spielcode);
        System.out.println();
        System.out.println("Möge das Glück mit dir sein, Held:in!");
        System.out.println("==========================================");
        System.out.println();

        // Ermöglicht interaktive Eingaben der Spieler:in im Terminal
        Scanner scanner = new Scanner(System.in);

        System.out.print("Gib den Namen deines Helden ein: ");
        String heldenname = scanner.nextLine();

        System.out.print("Gib dein Startkapital (Gold) ein: ");
        int gold = scanner.nextInt();

        final int MAX_LEVEL = 10;
        int lebenspunkte = 100;
        double staerke = 15.5;
        boolean lebendig = true;
        boolean trankDabei = true;

        /*
         * Startbedingungen beim Betreten des Verlieses anpassen:
         * Der Bonus erleichtert den Einstieg, der kleine LP-Abzug simuliert die Anstrengung.
         */
        gold += 25;
        lebenspunkte--;

        // Gleicher Datentyp wie staerke vermeidet unnötige Typfehler bei der Multiplikation
        double aktuellesLevelDouble = MAX_LEVEL;

        // Richtwert für spätere Kämpfe gegen Monster im Verlies
        double kampfkraft = staerke * aktuellesLevelDouble;

        // Glatte Ganzzahl für eine übersichtliche Statusanzeige
        int kampfkraftGanzzahl = (int) kampfkraft;

        // Für eine geplante Aufteilung der Beute auf eine Dreiergruppe
        int goldProSpieler = gold / 3;
        int goldRest = gold % 3;

        // Gibt der Spieler:in vor der Entscheidung einen Überblick über die aktuellen Werte
        System.out.println();
        System.out.println("==========================================");
        System.out.println("         S P I E L E R - S T A T U S      ");
        System.out.println("==========================================");
        System.out.println("Heldenname       : " + heldenname);
        System.out.println("Max-Level        : " + MAX_LEVEL);
        System.out.println("Lebenspunkte     : " + lebenspunkte);
        System.out.println("Gold (gesamt)    : " + gold);
        System.out.println("Staerke          : " + staerke);
        System.out.println("Kampfkraft (int) : " + kampfkraftGanzzahl);
        System.out.println("Gold / 3 Spieler : " + goldProSpieler + " pro Person (Rest: " + goldRest + ")");
        System.out.println("Lebendig         : " + lebendig);
        System.out.println("Trank dabei      : " + trankDabei);
        System.out.println("==========================================");
        System.out.println();

        // ==========================================
        // KN03: ENTSCHEIDUNG MIT SWITCH-CASE
        // ==========================================
        System.out.println("==========================================");
        System.out.println("   KN03: DER FUND DER GITARRE 'SOULREAPER'");
        System.out.println("==========================================");
        System.out.println("Du betrittst eine finstere Gruft und entdeckst auf einem Altar");
        System.out.println("die legendäre, verfluchte E-Gitarre von Muhammed Suiçmez:");
        System.out.println(">>> SOULREAPER <<<");
        System.out.println("Welches epische Stück möchtest du versuchen zu spielen?");
        System.out.println(" [1] Fermented Offal Discharge (Necrophagist)");
        System.out.println(" [2] Intentional Manslaughter (Dying Fetus)");
        System.out.println(" [3] Open Face Surgery (Cryptopsy)");
        System.out.println(" [4] One Rode to Asa Bay (Bathory)");
        System.out.print("Deine Wahl (1-4): ");

        int soloWahl = scanner.nextInt();
        System.out.println();

        // Jede Wahl führt zu einer anderen Spielreaktion bis hin zum Kraftverlust
        switch (soloWahl) {
            case 1:
                System.out.println(">>> UNFASSBAR! Auf der 'Soulreaper' spielst du 'Fermented Offal Discharge' mit perfektem Sweep-Picking!");
                System.out.println("Die Monster im Verlies erstarren vor technischer Brillanz und du erhältst Bonus-Respekt.");
                break;
            case 2:
            case 3:
                System.out.println(">>> Du versuchst dich mit der 'Soulreaper' an 'Intentional Manslaughter' oder 'Open Face Surgery'.");
                System.out.println("Der Fluch der extremen Riffs trifft dich hart! Der Kopf schwirrt dir, du verlierst Kraft.");
                staerke -= 2.5;
                System.out.println("Neue Stärke: " + staerke);
                break;
            case 4:
                System.out.println(">>> Du stimmst die 'Soulreaper' auf 'One Rode to Asa Bay' ein!");
                System.out.println("Die Wikinger-Hymne hallt durch die Hallen und deine Energie lässt den Fluch erblassen.");
                break;
            default:
                System.out.println(">>> Ungültige Eingabe! Ein schiefer Ton ertönt aus der 'Soulreaper'.");
                System.out.println("Du legst sie schnell wieder weg und gehst vorsichtig weiter.");
                break;
        }
        System.out.println("==========================================");

        // Begrenzt den Gültigkeitsbereich der Abschiedsmeldung auf das Ende des Abschnitts
        String lokalerHinweis;
        {
            lokalerHinweis = "Viel Erfolg im Verlies!";
            System.out.println(lokalerHinweis);
        }

        scanner.close();
    }
}
