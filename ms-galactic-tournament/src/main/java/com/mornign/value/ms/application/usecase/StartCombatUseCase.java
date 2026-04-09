package com.mornign.value.ms.application.usecase;

import com.mornign.value.ms.domain.model.combat.CombatRequestModel;
import com.mornign.value.ms.domain.model.combat.CombatResponseModel;

public interface StartCombatUseCase {
    CombatResponseModel execute(CombatRequestModel model);
}
