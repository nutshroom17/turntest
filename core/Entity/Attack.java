package entity;

import combat.ActionResult;

public class Attack implements Action {
   @Override
   public ActionResult excute(Entity actor, Entity target) {
      int damage = Math.max(actor.getATK() - target.getDEF(), 1);
      return new ActionResult(damage);
   }
}
