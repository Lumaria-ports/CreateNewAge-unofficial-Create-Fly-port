package org.antarcticgardens.cna.content.motor;

import com.zurrtum.create.foundation.blockEntity.SmartBlockEntity;
import com.zurrtum.create.foundation.blockEntity.behaviour.scrollValue.ServerKineticScrollValueBehaviour;

/** Speed dial whose limit depends on the motor tier. */
public class ServerMotorSpeedBehaviour extends ServerKineticScrollValueBehaviour {
    public ServerMotorSpeedBehaviour(SmartBlockEntity be) {
        super(be);
    }

    public void betweenValidated(int min, int max) {
        between(min, max);
        value = Math.clamp(value, min, max);
    }
}
