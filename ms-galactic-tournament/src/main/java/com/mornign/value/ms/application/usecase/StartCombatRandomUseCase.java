package com.mornign.value.ms.application.usecase;

import com.mornign.value.ms.domain.model.combat.CombatRandomRequestModel;
import com.mornign.value.ms.domain.model.combat.CombatRandomResponseModel;

public interface StartCombatRandomUseCase {
    CombatRandomResponseModel execute(CombatRandomRequestModel model);
}
