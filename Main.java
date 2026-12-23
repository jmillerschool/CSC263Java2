// ------------------------------------------------------------------------------------------------------------//
//                          Import Scanner Class
// Used to allow user input from the keyboard (console input).
// ------------------------------------------------------------------------------------------------------------//
import java.util.Scanner;

// ------------------------------------------------------------------------------------------------------------//
//                          ROOM CLASS
// Stores information about a room in the cave.
// Has code for both the Link list and the Tree
// ------------------------------------------------------------------------------------------------------------//

class Room
{
    // -------------------------------------------------------------//
    //                        Variables
    // ------------------------------------------------------------- //
    // Private because room information should only be changed by methods inside the Room class.
    private int roomNumber;
    // Private because the description belongs to this room and should not be modified directly from outside.
    private String description;

    // Pointer to next room (LINKED LISTS)
    Room next;

    // Tree branching choices
    Room left;
    Room right;

    // List of creatures in this room
    Creature creature;

    // -------------------------------------------------------------//
    //                        constructor
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public Room(int roomNumber, String description)
    {
        this.roomNumber = roomNumber;
        this.description = description;

        // set the rooms to null by default
        this.next = null;
        this.left = null;
        this.right = null;

        // No creature by default
        this.creature = null;

    }

    // -------------------------------------------------------------//
    //                        Display info
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public void displayRoom()
    {
        System.out.println("\n ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~  ROOM " + roomNumber + ": ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ \n "
                + description);
    }
}


// ------------------------------------------------------------------------------------------------------------//
//                      GAME CLASS
// contains game-related methods that control player movement and game logic.
// ------------------------------------------------------------------------------------------------------------//

class Game
{
    // This method moves the player from the current room to the next room in the linked list (if one exists).
    // We use static here so we can call moveForward() directly without needing to create a Game instance.
    public static Room moveForward(Room current)
    {
        // Check if there is a next room connected to the current room
        if (current.next != null)
        {
            // Move player to the next room
            return current.next;
        }
        else
        {
            //If No next room exists, so player cannot move forward
            System.out.println("You cannot move forward. This is the last room.");

            return current;
        }
    }
}



// ------------------------------------------------------------------------------------------------------------//
//                      PLAYER CLASS
// Stores information about the player.
// ------------------------------------------------------------------------------------------------------------//

class Player
{
    // -------------------------------------------------------------//
    //                        Variables
    // ------------------------------------------------------------- //
    // Private because only the Player class should directly change or access the player's name.
    private String name;
    // Private because health should be controlled by methods instead of being changed by any class in the program.
    private int health;

    // -------------------------------------------------------------//
    //                        constructor
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public Player(String name, int health)
    {
        this.name = name;
        this.health = health;
    }

    // -------------------------------------------------------------//
    //                        Display info
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public void displayPlayer()
    {
        System.out.println("Player " + name + " has " + health + " health remaining.");
    }

    // -------------------------------------------------------------//
    //                      Take Damage Method
    // Reduces player health when attacked.
    // -------------------------------------------------------------//
    public void takeDamage(int damage)
    {
        // Subtract damage from the player's current health
        health = health - damage;

        System.out.println("================================");
        System.out.println(name + " takes" + damage + " damage.");

        // Prevent health from becoming a negative number
        if (health <0)
        {
            health = 0;
        }

        // Display the player's remaining health
        System.out.println(name + " now has " + health + " health remaining.");
        System.out.println("================================");
    }

    // -------------------------------------------------------------//
    //              Take Damage (BAD ENDING VERSION)
    // This method is used for bad endings ONLY.
    // -------------------------------------------------------------//
    public void takeFatalDamage(int damage)
    {
        // Apply damage
        health = health - damage;

        // Prevent negative health
        if (health < 0)
        {
            health = 0;
        }

        // display the damgage message
        System.out.println("================================");
        System.out.println(name + " takes " + damage + " FATAL damage!");

        // Show final health
        System.out.println(name + " now has " + health + " health remaining.");

        // Force death message
        System.out.println("================================");
        System.out.println("          YOU DIED");
        System.out.println("================================");
    }


}


// ------------------------------------------------------------------------------------------------------------//
//                     CREATURE CLASS
// Parent class for all cave creatures.
// ------------------------------------------------------------------------------------------------------------//

class Creature
{
    // -------------------------------------------------------------//
    //                        Variables
    // ------------------------------------------------------------- //
    // Protected because child classes such as FriendlyCreature and HostileCreature need access to it.
    protected String name;
    protected String description;

    // -------------------------------------------------------------//
    //                        constructor
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public Creature(String name, String description)
    {
        this.name = name;
        this.description = description;
    }

    // -------------------------------------------------------------//
    //                       interact method
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public void interact()
    {
        System.out.println("A creature called " + name + " . " + description);
    }
}


// ------------------------------------------------------------------------------------------------------------//
//                   FRIENDLY CHILD CREATURE CLASS
// ------------------------------------------------------------------------------------------------------------//

class FriendlyCreature extends Creature
{
    // -------------------------------------------------------------//
    //                        constructor
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public FriendlyCreature(String name, String description)
    {
        super(name,description);
    }

    // -------------------------------------------------------------//
    //                      Override Interact
    // ------------------------------------------------------------- //
    @Override
    public void interact()
    {
        System.out.println("A friendly looking creature called " + name + " . " + description);
    }
}


// ------------------------------------------------------------------------------------------------------------//
//                  HOSTILE CHILD CREATURE CLASS
// ------------------------------------------------------------------------------------------------------------//

class HostileCreature extends Creature
{
    // -------------------------------------------------------------//
    //                        constructor
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public  HostileCreature(String name, String description)
    {
        super(name, description);
    }

    // -------------------------------------------------------------//
    //                      Override Interact
    // ------------------------------------------------------------- //
    @Override
    public void interact()
    {
        System.out.println("A hostile looking creature called " + name + " . " + description);
    }
}


// ------------------------------------------------------------------------------------------------------------//
//                                  AI NAME CLASS
// ------------------------------------------------------------------------------------------------------------//

class AI
{
    // -------------------------------------------------------------//
    //                        Variables
    // ------------------------------------------------------------- //
    private String aiName;

    // -------------------------------------------------------------//
    //                        constructor
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public  AI(String aiName)
    {
        this.aiName = aiName;
    }

    // -------------------------------------------------------------//
    //                       Scan/display Method
    // Public because Main and other classes need to call it.
    // ------------------------------------------------------------- //
    public void scan(String creatureName, String description, boolean friendly)
    {
        System.out.println(" \n **********   Beep .. Beep .. Beep ...  BEEP  *********");
        System.out.println(aiName + " SCAN REPORT");
        System.out.println("Creature: " + creatureName);

        //  see if the creature is friendly or hostile and print correct
        if (friendly == true)
        {
            System.out.println("Status: FRIENDLY");
        }
        else
        {
            System.out.println("Status: HOSTILE");
        }

        System.out.println("Details: " + description);
        System.out.println("*************  That .. is .. all ...  BEEP  ************* \n");
    }
}


// ------------------------------------------------------------------------------------------------------------//
//                                  AI Startup Showing Multithreading
// ------------------------------------------------------------------------------------------------------------//
// "extends Thread" means this class can run independently of main()
class AIStartup extends Thread
{
    // run() is the code that actually executes when the thread starts
    // You NEVER call run() directly — you use start() instead
    public void run()
    {
        try
        {
            // Print first startup message immediately
            System.out.println("Loading AI systems...");

            // Pause this thread for 1 second (1000 milliseconds)
            // This does NOT stop the whole program — only this thread pauses
            Thread.sleep(1000);

            // Next step in the AI boot process
            System.out.println("Checking memory...");

            // Pause again for realism
            Thread.sleep(1000);

            // Another startup step
            System.out.println("Repairing damaged files...");

            // Final pause LOL
            Thread.sleep(1000);

            // Final message when boot is complete
            System.out.println("AI Online.");
        }

        // This catches errors if the thread is interrupted while sleeping
        catch (InterruptedException e)
        {
            System.out.println("Startup interrupted.");
        }
    }
}




// ------------------------------------------------------------------------------------------------------------//
//                         MAIN CLASS
// ------------------------------------------------------------------------------------------------------------//

public class Main
{
    public static void main(String[] args)
    {
        // Creates a Scanner object called 'input' This connects the program to the keyboard so the user can type responses
        Scanner input = new Scanner(System.in);

        // This prepares the AI startup sequence but does NOT run it yet
        AIStartup startup = new AIStartup();

        // This tells Java to run the run() method in a separate thread (concurrently with main)
        startup.start();

        try
        {
            // join() makes the MAIN thread wait until the AIStartup thread finishes
            startup.join();
        }
        catch (InterruptedException e)
        {
            // This runs if something interrupts the waiting process
            System.out.println("Startup interrupted.");
        }

        // -------------------------------------------------------------//
        //                      Vars for input/
        // -------------------------------------------------------------//
        String playerName;
        String aiName;
        // start at -1 as there is no room -1
        int deathroom = -1;
        boolean survived = false;


        // -------------------------------------------------------------//
        //                       Intro
        // -------------------------------------------------------------//
        System.out.println("================================");
        System.out.println("     MAZE OF THE STAR CAVE");
        System.out.println("================================");

        System.out.println("Your ship has crashed while trying to escape from space pirates.");
        System.out.println("The onboard AI has been damaged and is reset, flashing :...\n");

        // -------------------------------------------------------------//
        //                       Player Setup
        // -------------------------------------------------------------//
        // have the player input name
        System.out.println("PLEase enTer your nAme: ");
        playerName = input.nextLine();

        // have the player name the AI
        System.out.println("PleaSe enTEr the nAMe of tHis Ai asSistAnt: ");
        aiName = input.nextLine();

        // Startup introductions
        System.out.println("\n System reboot complete...");
        System.out.println(aiName + " is now online.");
        System.out.println("Welcome " + playerName + ".\n");

        // create player and Ai objects
        Player player = new Player(playerName, 25);
        AI computer = new AI(aiName);

        // -------------------------------------------------------------//
        //                    Rooms 1-3 LINKED LIST ROOMS
        // -------------------------------------------------------------//
        Room room1 = new Room(1,
                "You have no idea how long you were knocked out for.\n" +
                        "\nYour mouth is dry your body weak — you are extremely hungry and thirsty.\n" +

                        "\nYour ship lies half-buried in black stone after a violent crash." +
                        "\nSparks flicker from broken panels while distant cave winds echo through the hull.\n" +

                        "\nThe cave around you is massive with glowing mineral veins pulsing faintly in the darkness." +
                        "\nEverything feels unfamiliar ... unstable ... wrong.\n" +

                        "\nOne narrow passage leads deeper into the unknown.");

        Room room2 = new Room(2,
                "The narrow passage twists downward forcing you to crawl on your " +
                    "\nhands and knees through cold stone. The air smells of damp earth and something strangely metallic. " +
                    "\nFaint scratches cover the tunnel walls as though countless creatures have squeezed through here over many years.\n" +

                    "\nSeveral times you think you hear movement ahead but when you stop to listen only silence answers. " +
                    "\nThe passage eventually widens enough for you to stand opening into a much larger chamber beyond.");

        Room room3 = new Room(3,
                "You step into an enormous cavern illuminated by hundreds of pale blue crystal formations hanging" +
                        "\n from the ceiling. Their soft glow reflects across pools of water scattered throughout the " +
                        "\nchamber making the cave seem almost alive. In the center stands a towering stone pillar covered " +
                        "\nin strange markings that resemble an unknown language. As you approach the distant sounds of " +
                        "\ncreatures echo from different parts of the cavern. Two distinct paths lie ahead.\n" +

                        "\nTo your LEFT, a dark passage slopes downward toward the sound of rushing water." +
                        "\nMoist air drifts from the tunnel carrying the scent of moss and underground rivers.\n" +

                        "\nTo your RIGHT, a higher tunnel winds upward into the darkness. Strange clicking noises " +
                        "\noccasionally echo from within followed by the flutter of unseen wings.");

        // -------------------------------------------------------------//
        //                    Rooms 4-9 Binary Trees Rooms
        // -------------------------------------------------------------//
        Room room4 = new Room(4,
                "The tunnel opens into a wide cavern where the air feels strangely warm and unstable." +
                        "\nEvery sound stretches longer than it should as if the cave itself is distorting reality.\n" +

                        "\nHigh above something large clings to the ceiling structures." +
                        "\nIts shape shifts slowly — six elongated wing structures unfold and refold in a slow rhythmic motion." +
                        "\nThe movement is unnatural too smooth, too deliberate." +
                        "\nSoft clicking sounds echo through the stone but never seem to come from a fixed direction.\n" +

                        "\nThe walls here are covered in faint cracks that pulse slightly when you look at them." +
                        "\nIt almost feels like the cavern is breathing.\n" +

                        "\nTwo paths split from this chamber." +
                        "\nTo the LEFT jagged stone collapses into a deeper tunnel lined with broken rock and dust.\n" +

                        "\nTo the RIGHT a smoother passage slopes downward, glowing faintly with blue mineral light.");

        Room room5 = new Room(5,
                "You step into what appears to be a stable stone chamber, but something feels wrong immediately." +
                        "\nThe ground here is unusually smooth, almost polished, as if it has been worn down over time by something moving beneath it.\n" +

                        "\nSmall vibrations travel through the floor in irregular patterns" +
                        "\nNot enough to see — but enough to feel in your boots.\n" +

                        "\nFragments of stone shift slightly when you look away, then settle again when you look back.\n" +
                        "\nThe cave is quiet… too quiet.\n" +

                        "\n Two exits are visible." +
                        "\nTo the LEFT, a narrow tunnel collapses into darker rock passages filled with sharp edges.\n" +
                        "\nTo the RIGHT, a slanted corridor leads upward, where faint scraping sounds echo from deep within the stone.");

        Room room6 = new Room(6,
                "You descend into a fractured tunnel where the walls are split by deep vertical cracks." +
                        "\nCold air rushes upward from below carrying the smell of wet stone and something metallic.\n" +

                        "\nThe deeper you go the more unstable the structure becomes." +
                        "\nSmall pebbles fall constantly from the ceiling echoing far into the darkness below.\n" +

                        "\nStrange symbols are carved into the walls here — not like writing but like warnings." +
                        "\nThey appear rushed and uneven as if whoever made them was trying to escape something.\n" +

                        "\nThe tunnel splits again ahead but both paths feel equally unsafe." +
                        "\nLEFT PATH: The passage collapses into jagged ruins, barely held together by fractured stone.\n" +
                        "\nRIGHT PATH: A narrow shaft drops downward, where faint echoes rise from deep below."
        );
        Room room7 = new Room(7,
                "You follow the right passage as it widens into a quiet cavern filled with smooth polished stone." +
                        "\nThe air here is lighter almost still as if the cave has stopped breathing for a moment.\n" +

                        "\nSoft echoes drift through the chamber in slow repeating patterns." +
                        "\nThey are not threatening — more like distant calls that never quite repeat the same way twice.\n" +

                        "\nFaint light seeps through cracks in the ceiling revealing long natural shelves carved into the rock." +
                        "\nNothing here feels broken or collapsed ... only shaped over time.\n" +

                        "\nThe tunnel ahead continues forward, but for now the space feels strangely calm compared to what you left behind." +
                        "\nLEFT PATH: A narrow crack in the stone leads downward into darker tunnels.\n"

        );

        Room room8 = new Room(8,
                "\nYou descend into a steep tunnel where the walls narrow until you are forced to move sideways." +
                        "\nThe air grows colder with every step and the sound of dripping water echoes too loudly in the tight space.\n" +

                        "\nThe stone beneath your feet feels unstable shifting slightly with each movement." +
                        "\nDeep scratch marks line the walls here as if something large has been dragged through repeatedly.\n" +

                        "\nThe tunnel suddenly opens into a low chamber filled with broken rock and scattered bone fragments." +
                        "\nThe floor is uneven forcing you to slow your steps as shadows flicker across the walls.\n" +

                        "\nSomething is already here ... and it is moving closer without making a sound.\n" +

                        "\nTwo exits are visible ahead." +
                        "\nLEFT PATH: A collapsed tunnel filled with loose rubble and falling debris.\n" +
                        "\nRIGHT PATH: A narrow passage disappears into complete darkness where faint scraping sounds echo."
        );

        Room room9 = new Room(9,
                "The passage narrows until it feels less like a tunnel and more like a throat of stone." +
                        "\nEvery step forward sends small vibrations through the walls as if the cave is reacting to your presence.\n" +

                        "\nThe air becomes heavy and stale making it harder to breathe with each passing second." +
                        "\nFaint scraping sounds echo from all directions but there is no visible source.\n" +

                        "\nThe walls here are covered in deep claw marks layered over each other as if something has been trapped here for a very long time." +
                        "\nSome of the marks are fresh.\n" +

                        "\nA low opening appears ahead barely tall enough to crawl through." +
                        "\nBeyond it darkness pulses unnaturally, like something alive waiting on the other side.\n" +

                        "\nThere is only ONE PATH forward." +
                        "\nFORWARD: A collapsing tunnel leading into an unknown chamber where escape signals fade completely."

        );

        Room room10 = new Room(10,
                "The tunnel opens into a wide chamber where the air suddenly feels lighter and clean." +
                        "\nThe oppressive weight of the cave is gone replaced by a calm stillness you have not felt since the crash.\n" +

                        "\nSoft light filters through a collapsed stone archway ahead revealing the outside world." +
                        "\nFor the first time you can see real sky — faint, but real.\n" +

                        "\nThe cave behind you no longer feels like it is watching." +
                        "\nIt feels ... distant. Quiet. Finished.\n" +

                        "\nYou step forward and the stone beneath you gives way into open air." +
                        "\nThe system inside your suit flickers ...stabilize.... then begins broadcasting a rescue signal.\n" +

                        "\nESCAPE ROUTE CONFIRMED." +
                        "\nGOOD ENDING REACHED: You have survived the cave."
        );

        Room room11 = new Room(11,
                "The tunnel tightens until you are forced to turn sideways to continue forward." +
                        "\nEvery step feels unstable as if the ground beneath you is slightly shifting out of sync with your movement.\n" +

                        "\nThe air grows colder and heavier the deeper you go and faint echoes bounce in ways that make no sense." +
                        "\nIt feels like the cave is folding in on itself.\n" +

                        "\nWithout warning the stone beneath your feet collapses inward." +
                        "\nThe floor vanishes completely revealing a vertical drop hidden beneath the tunnel.\n" +

                        "\nYou fall immediately." +
                        "\nThere is no wall to grab no ledge to catch—only open darkness rushing past you.\n" +

                        "\nYour impact comes before you can even process the end." +
                        "\nA sharp crack echoes through the cavern as everything goes black.\n" +

                        "\n(-25 HEALTH)"
        );

        Room room12 = new Room(12,
                "The passage opens suddenly into a vast underground world unlike anything you expected." +
                        "\nThe oppressive stone and darkness vanish replaced by open space filled with soft natural light.\n" +

                        "\nMassive fungal forests stretch across the cavern floor glowing gently in shades of green and gold." +
                        "\nRoots from enormous underground trees weave through crystal-rich soil pulsing with faint life.\n" +

                        "\nWarm air flows through the cavern like a natural breeze carrying the scent of wet earth and growth." +
                        "\nFor the first time since the crash the world does not feel hostile.\n" +

                        "\nThis place is alive... but peaceful.\n" +

                        "\nYou realize you are no longer lost." +
                        "\nYou have found something new instead of something broken.\n" +

                        "\nGOOD ENDING: You discovered a hidden underground ecosystem and survived."
        );

        Room room13 = new Room(13,
                "The tunnel gradually opens into a wide stable cavern lit by soft reflections bouncing off smooth crystal walls." +
                        "\nThe oppressive pressure of the deeper cave begins to fade here replaced by a strange calm silence.\n" +

                        "\nAs you step forward, you hear a familiar voice echo through the chamber." +
                        "\nAt first you think it is your imagination ... until it calls your name again.\n" +

                        "\nA figure emerges from the passage ahead." +
                        "\nIt is your best friend from the base — exhausted, covered in travel dust, but alive.\n" +

                        "\nThey rush toward you without hesitation." +
                        "\n\"I thought I lost you in the crash signal!!! I’ve been searching for days!\n" +

                        "\nFor the first time since everything went wrong you are not alone.\n" +

                        "\nThey help you stabilize your gear and guide you toward a safe evacuation route." +

                        "\nGOOD ENDING: You were rescued by your ally and escaped the cave system together."
        );

        Room room14 = new Room(14,
                "The tunnel slopes downward into a narrow stone corridor that feels tighter with every step." +
                        "\nAt first it seems like a normal passage ... until you notice the walls subtly shifting behind you.\n" +

                        "\nA deep grinding sound echoes through the rock." +
                        "\nSmall cracks form in the ceiling slowly spreading across the surface like veins.\n" +

                        "\nYou turn back." +
                        "\nThe entrance is gone.\n" +

                        "\nThe cave has sealed itself shut behind you.\n" +

                        "\nThe air begins to grow heavy and thin." +
                        "\nEach breath feels harder than the last as the chamber slowly compresses inward.\n" +

                        "\nThe walls are closing." +
                        "\nThere is nowhere left to run.\n" +

                        "\n(-25 HEALTH)"
        );

        Room room15 = new Room(15,
                "You emerge into what feels like the deepest point of the cave system." +
                        "\nThere is no sound here. No wind. No movement.\n" +

                        "\nThe walls are smooth and unnatural as if carved by something far larger than anything you have seen." +
                        "\nEvery direction looks the same — there is no clear path back.\n" +

                        "\nYour AI system flickers weakly in your ear struggling to maintain connection." +
                        "\nStatic fills the silence.\n" +

                        "\nThen even that fades.\n" +

                        "\nYou realize the truth." +
                        "\nThere is no rescue signal here." +
                        "\nNo way out." +
                        "\nNo return path.\n" +

                        "\nOnly the cave remains.\n" +

                        "\nFINAL ENDING: You are permanently lost within the Star Cave system."
        );

        // link the rooms together for linked rooms
        room1.next = room2;
        room2.next = room3;

        // link the rooms together for Binary tree rooms
        room3.left = room4;
        room3.right = room5;

        room4.left = room6;
        room4.right = room7;

        room5.left = room8;
        room5.right = room9;

        room6.left = room10;
        room6.right = room11;

        room7.left = room12;
        room7.right = null;

        room8.left = room13;
        room8.right = room14;

        room9.left = room15;
        room9.right = null;

        // Ending rooms
        room10.next = null;
        room10.right = null;
        room10.left = null;

        room11.next = null;
        room11.right = null;
        room11.left = null;

        room12.next = null;
        room12.right = null;
        room12.left = null;

        room13.next = null;
        room13.right = null;
        room13.left = null;

        room14.next = null;
        room14.right = null;
        room14.left = null;

        room15.next = null;
        room15.right = null;
        room15.left = null;

        //  Track where the player is
        Room currentRoom = room1;

        // -------------------------------------------------------------//
        //                       Creatures
        // -------------------------------------------------------------//
        FriendlyCreature lizard = new FriendlyCreature(
                "Glow Lizard",
                " A small luminescent lizard " +
                        "\n clings to the crystal wall. Its body pulses with soft blue light illuminating the shadows around it. " +
                        "\n It tilts its head at you curiously and stares at you with an unsettling sense of judgment with its" +
                        "\n beady eyes. ");

        FriendlyCreature watcher = new FriendlyCreature(
                "Crystal Watcher",
                "A tall six-legged creature stands motionless beside the glowing stone pillar. " +
                        "\n Its translucent body appears to be made of crystal and faint purple light pulses beneath its surface. " +
                        "\n Although it watches your every movement with four unblinking eyes it shows no signs of aggression. " +
                        "\n When you approach it slowly points one claw toward the stone markings before returning to its silent vigil.");

        FriendlyCreature wingedStretcher = new FriendlyCreature(
                "Six-Wing Stretcher",
                "A bat-like creature with six elongated wings. It stretches slowly across the ceiling " +
                        "\n making soft distorted clicking noises just beyond hearing range. It does not attack... yet."
        );

        HostileCreature rockBiter = new HostileCreature(
                "Stone Burrower",
                "A rock-like insect hidden beneath the cave floor. It blends perfectly with stone until it moves. " +
                        "\n WARNING It reacts violently when disturbed."
        );

        HostileCreature caveRipper = new HostileCreature(
                "Cave Ripper",
                "A thin pale creature embedded in the fractured stone walls. " +
                        "\nIt remains completely still until you pass too close then its body unhooks from the rock and lashes out." +
                        "\n Its limbs are sharp like broken crystal designed to tear through armor and flesh in a single strike. "
        );

        FriendlyCreature caveWhistler = new FriendlyCreature(
                "Cave Whistler",
                "A small bird-like creature with no visible eyes perched on smooth stone ledges. " +
                        "It produces soft rhythmic whistles that echo through the tunnel strangely calming despite the surrounding darkness. " +
                        "It does not move away when approached only tilts its head as if listening to something deeper in the cave."
        );

        HostileCreature boneCrawler = new HostileCreature(
                "Bone Crawler",
                "A thin insect-like creature with a cracked stone shell and jagged limbs. " +
                        "It moves by dragging itself across the ground silently using bone-like hooks to pull forward. " +
                        "It reacts aggressively to movement and strikes fast from the darkness."
        );

        FriendlyCreature caveSeer = new FriendlyCreature(
                "Cave Seer",
                "A thin pale creature with harsh glowing markings across its body. " +
                        "It stands motionless in the narrow tunnel but its posture is tense and unstable as if it has been waiting for something it does not want to see. " +
                        "Its head jerks toward you suddenly and it emits low broken whistles that sound more like warnings than greetings. " +
                        "It does not attack ... but it refuses to look at the path ahead."
        );

        // Assign creatures to rooms
        room1.creature = lizard;
        room3.creature = watcher;
        room4.creature = wingedStretcher;
        room5.creature = rockBiter;
        room6.creature = caveRipper;
        room7.creature = caveWhistler;
        room8.creature = boneCrawler;
        room9.creature = caveSeer;

        // -------------------------------------------------------------//
        //                Game Loop
        //keeps the game running until the player chooses to exit.
        // -------------------------------------------------------------//
        while (true)
        {
            // PLAYER STATUS DISPLAY (displays before each room)
            System.out.println("================================");
            player.displayPlayer();
            System.out.println("================================");

            // SHow current room to the player
            currentRoom.displayRoom();

            // BAD ENDING CHECKS
            if (currentRoom == room11)
            {
                // set deathroom
                deathroom = 11;

                // adding damage
                player.takeFatalDamage(25);

                System.out.println("\nGAME OVER.");
                break;
            }

            if (currentRoom == room14)
            {
                // set deathroom
                deathroom = 14;

                // adding damage
                player.takeFatalDamage(25);

                System.out.println("\nGAME OVER.");
                break;
            }

            if (currentRoom == room15)
            {
                // set deathroom
                deathroom = 15;

                // adding damage
                player.takeFatalDamage(25);

                System.out.println("\nGAME OVER.");
                break;
            }

            // Good ending Checks
            if (currentRoom == room10 || currentRoom == room12 || currentRoom == room13)
            {
                // player survived yeah!!!
                survived = true;
            }

            //ENDING ROOM DETECTION SYSTEM - Check to see if room has left, right or next
            if (currentRoom.left == null && currentRoom.right == null && currentRoom.next == null)
            {
                System.out.println("\n================================");
                System.out.println("           ENDING REACHED");
                System.out.println("================================");
                System.out.println("\nThis path has come to an end.");

                System.out.println("\nGAME OVER.");
                break;
            }

            //show the creatures in rooms
            if (currentRoom.creature != null)
            {
                computer.scan(
                        currentRoom.creature.name,
                        currentRoom.creature.description,
                        (currentRoom.creature instanceof FriendlyCreature)
                );

                // if creature is hostile give player 5 damage
                if (currentRoom.creature instanceof HostileCreature)
                {
                    player.takeDamage(5);
                }
            }

            // -------------------------------------------------------------//
            //              UNIVERSAL ROOM CHOICE SYSTEM
            // Works for BOTH linked list and tree rooms
            // -------------------------------------------------------------//

            // -------------------------------------------------------------//
            // If the room has LEFT/RIGHT options, treat it like a tree node
            // -------------------------------------------------------------//
            if (currentRoom.left != null || currentRoom.right != null)
            {
                System.out.println("\nChoose a path:");

                if (currentRoom.left != null)
                {
                    System.out.println("1. Go LEFT");
                }

                if (currentRoom.right != null)
                {
                    System.out.println("2. Go RIGHT");
                }
                // Get player input for branch choice
                int choice = input.nextInt();

                // ---------------------------------------------------------//
                //                PROCESS TREE MOVEMENT
                // ---------------------------------------------------------//

                if (choice == 1 && currentRoom.left != null)
                {
                    // Move player into LEFT branch room
                    currentRoom = currentRoom.left;
                }
                else if (choice == 2 && currentRoom.right != null)
                {
                    // Move player into RIGHT branch room
                    currentRoom = currentRoom.right;
                }
                else
                {
                    System.out.println("Invalid choice.");
                }
            }
            else
            {
                // ---------------------------------------------------------//
                //              LINKED LIST / LINEAR ROOM LOGIC
                // ---------------------------------------------------------//

                System.out.println("\nWhat would you like to do?");
                System.out.println("1. Move forward");
                System.out.println("2. Exit game");
                // Get player input for linear movement
                int choice = input.nextInt();
                input.nextLine();

                // ---------------------------------------------------------//
                //                PROCESS LINEAR MOVEMENT
                // ---------------------------------------------------------//
                if (choice == 1)
                {
                    // Move to next room in the linked list
                    currentRoom = Game.moveForward(currentRoom);
                }
                else if (choice == 2)
                {
                    // Exit the game loop
                    System.out.println("Game over.");
                    break;
                }
                else
                {
                    // handles invalid choices
                    System.out.println("Invalid choice.");
                }
            }
        }
        // ---------------------------------------------------------//
        //              Advanced Input/Output Message
        // ---------------------------------------------------------//
        System.out.println("\n================================");
        System.out.println("          GAME SUMMARY");
        System.out.println("================================");

        System.out.println("Player Name: " + playerName);
        System.out.println("AI Name: " + aiName);

        if (survived)
        {
            System.out.println("Result: SURVIVED! Great Job!");
        }
        else
        {
            System.out.println("Result: DIED. Please try again!");
            System.out.println("Death Room: " + deathroom);
        }

        System.out.println("================================");
    }
}