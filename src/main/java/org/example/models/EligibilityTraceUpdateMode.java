package org.example.models;

/**
 * @author erkankaryagdı
 * Enum sınıfı iki değer içerir: ReplaceTrace ve AccumulateTrace.
 * Uygunluk kontrolü yapar.ReplaceTrace ve AccumalateTracedir.
 * Bu enum sınıfı, öğrenme algoritmasında uygunluk değerlerinin nasıl güncelleneceğini belirlemek için kullanılır.
 */
public enum EligibilityTraceUpdateMode {
    ReplaceTrace,
    AccumulateTrace
}
