package finalProjectASD_kel4;

// Ilustrasi ASCII makanan. Tanda \\ di Java = satu karakter \
class AsciiArt {

    static final String[] MANGKUK = {
        "            ) )     ( (          ",
        "           ( (       ) )         ",
        "        _.-~~~~~~~~~~~~~~-._     ",
        "       /  o    ~~   o   ~~   \\   ",
        "      |  ~~   o   ~~    o     |  ",
        "       \\                     /   ",
        "        '.                 .'    ",
        "          '-._________.-'        ",
        "            |_________|          "
    };

    static final String[] PIRING = {
        "                                 ",
        "            .~~~-~~~~-~~.        ",
        "           ( .   o   o . )        ",
        "        _.-~'-._______.-'~-._     ",
        "       /  ~   ~   ~   ~   ~   \\   ",
        "       \\______________________/   ",
        "          '--------------'        "
    };

    static final String[] MINUMAN = {
        "               /                  ",
        "              /                   ",
        "         ____/_____               ",
        "        |  ~  ~  ~ |              ",
        "        | [] ~  [] |              ",
        "        |  ~ [] ~  |              ",
        "         \\  ~  ~  /               ",
        "          \\______/                ",
        "          '------'                "
    };

    static final String[] BURGER = {
        "            ,-~~~~~~~~-.          ",
        "          .' o   o   o  '.        ",
        "         (________________)       ",
        "          ~~~~~~~~~~~~~~~~~       ",
        "         ================         ",
        "         ################         ",
        "         (________________)       "
    };

    static final String[] DIMSUM = {
        "       .-~~~~~~~~~~~~-.\n",
        "      /   .------.     \\\n",
        "     |   (  o  o  )     |\n",
        "     |    \\______/      |\n",
        "      \\   CHEESE       /\n",
        "       '-._________.-'"
    };

    static final String[] SNACK_BengBeng = {
        "       ______________\n",
        "      / BENG-BENG   /\n",
        "     /==============/\n",
        "    |  CHOCOLATE   |\n",
        "    |  CRISPY BAR |\n",
        "    |_____________|"
    };

    static final String[] SNACK_Kanzler = {
        "       ______________\n",
        "      /  KANZLER   /\n",
        "     /============/\n",
        "    |  SAUSAGE    |\n",
        "    |   SNACK     |\n",
        "    |____________|"
    };

    static final String[] AIR = {
        "         ______\n",
        "        |______|\n",
        "        |      |\n",
        "       /        \\\n",
        "      |  WATER   |\n",
        "      |          |\n",
        "      \\________/"
    };

    static String[] ambil(int jenis) {
        switch (jenis) {
            case InfoKantin.MANGKUK: return MANGKUK;
            case InfoKantin.PIRING:  return PIRING;
            case InfoKantin.MINUMAN: return MINUMAN;
            case InfoKantin.DIMSUM: return DIMSUM;
            case InfoKantin.SNACK_BengBeng: return SNACK_BengBeng;
            case InfoKantin.SNACK_Kanzler: return SNACK_Kanzler;
            case InfoKantin.AIR: return AIR;
            default:                 return BURGER;
        }
    }
}
