package jeu.Observateur;

import java.util.List;

public interface Observable {
    List<Observateur> getObservateurs();
    
    default public void attacheObservateur(Observateur o){
        getObservateurs().add(o);
    }
    default public void detacheObservateur(Observateur o){
        getObservateurs().remove(o);
    }
    default public void notifieObservateurs(){
        for (Observateur o : getObservateurs()){
            o.actualise();
        }
    }
}
