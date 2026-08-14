package Characters;

import Spells.SpellsBehavior;

public abstract class Character {

    public SpellsBehavior spellsBehavior;

    public void spell(){
        spellsBehavior.spell();
    }

    public void setSpellsBehavior(SpellsBehavior spellsBehavior){
        this.spellsBehavior = spellsBehavior;
    }
}