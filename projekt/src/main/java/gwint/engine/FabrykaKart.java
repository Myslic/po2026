package gwint.engine;

import gwint.effects.*;
import gwint.model.KartaJednostki;
import gwint.model.TypRzedu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FabrykaKart {

    public static List<KartaJednostki> stworzTalieStartowa() {
        List<KartaJednostki> talia = new ArrayList<>();
        // 6x Rekrut (daje 1 złota na zakupy, 1 siły)
        for (int i = 0; i < 6; i++) {
            talia.add(new KartaJednostki("Biedna Piechota", 0, 1, 1, TypRzedu.BLISKIE_STARCIE, new BrakEfektu()));
        }
        // 4x Zwiadowca (daje 2 złota, 2 siły)
        for (int i = 0; i < 4; i++) {
            talia.add(new KartaJednostki("Zwiadowca", 0, 2, 2, TypRzedu.DALEKI_ZASIEG, new BrakEfektu()));
        }
        return talia;
    }

    public static List<KartaJednostki> stworzPuleTawerny() {
        List<KartaJednostki> pula = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            pula.add(new KartaJednostki("Rębacze z Crinfrid", 3, 1, 4, TypRzedu.BLISKIE_STARCIE, new EfektWiezi()));
            pula.add(new KartaJednostki("Niebieskie Pasy", 4, 1, 4, TypRzedu.BLISKIE_STARCIE, new EfektWiezi()));
            pula.add(new KartaJednostki("Medyczka z Burej Chorągwi", 5, 2, 3, TypRzedu.OBLEZENIE, new EfektMedyka()));
            pula.add(new KartaJednostki("Jaskier (Trubadur)", 6, 2, 2, TypRzedu.BLISKIE_STARCIE, new EfektRoguDowodcy()));
            pula.add(new KartaJednostki("Czarodziejka z Koviru", 5, 1, 3, TypRzedu.DALEKI_ZASIEG, new EfektMrozu()));
            pula.add(new KartaJednostki("Trebusz", 4, 0, 6, TypRzedu.OBLEZENIE, new BrakEfektu()));
            pula.add(new KartaJednostki("Geralt z Rivii", 8, 2, 10, TypRzedu.BLISKIE_STARCIE, new BrakEfektu()));
            pula.add(new KartaJednostki("Yennefer z Vengerbergu", 7, 3, 7, TypRzedu.DALEKI_ZASIEG, new EfektMedyka()));
        }
        Collections.shuffle(pula);
        return pula;
    }
}