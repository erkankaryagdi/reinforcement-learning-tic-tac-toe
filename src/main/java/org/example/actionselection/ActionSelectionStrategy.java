package org.example.actionselection;

import org.example.models.QModel;
import org.example.models.UtilityModel;
import org.example.utils.IndexValue;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/**
 * @author erkankaryagdı
 * "ActionSelectionStrategy" adında bir arayüz tanımlar.
 * Bu arayüz, QModel ve UtilityModel modellerinde kullanılmak üzere bir eylem seçme stratejisi için metodlar içermektedir.
 * Arayüz, seçilecek eylemi belirlemek için "selectAction" metodlarını, stratejinin prototipini almak için "getPrototype" metodunu ve stratejinin özelliklerini almak için "getAttributes" metodunu içermektedir.
 * Base strateji classıdır.
 */
public interface ActionSelectionStrategy extends Serializable, Cloneable {
    IndexValue selectAction(int stateId, QModel model, Set<Integer> actionsAtState);

    IndexValue selectAction(int stateId, UtilityModel model, Set<Integer> actionsAtState);

    String getPrototype();

    Map<String, String> getAttributes();
}
