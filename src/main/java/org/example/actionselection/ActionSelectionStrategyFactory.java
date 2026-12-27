package org.example.actionselection;

import java.util.HashMap;
import java.util.Map;

/**
 * @author furkangunes
 */
public class ActionSelectionStrategyFactory {
    /**
     * @param conf Metin dizesidir ve bir yapılandırma bilgisini temsil eder. Bu yapılandırma bilgisi, ActionSelectionStrategy nesnesini oluşturmak için kullanılacaktır.
     * @return ActionSelectionStrategy
     * Gelen string veri çözümlenerek ActionSelectionStrategy objesi yaratılır.
     */
    public static ActionSelectionStrategy deserialize(String conf) {
        String[] comps = conf.split(";");

        HashMap<String, String> attributes = new HashMap<String, String>();
        for (int i = 0; i < comps.length; ++i) {
            String comp = comps[i];
            String[] field = comp.split("=");
            if (field.length < 2) continue;
            String fieldname = field[0].trim();
            String fieldvalue = field[1].trim();

            attributes.put(fieldname, fieldvalue);
        }
        if (attributes.isEmpty()) {
            attributes.put("prototype", conf);
        }
        /**
         * Seri hale getirilmiş özelliklerin içinde "prototype" anahtarını kullanarak, nesnenin hangi tip olduğu belirlenir.
         * Eğer prototype "GreedyActionSelectionStrategy", "SoftMaxActionSelectionStrategy", "EpsilonGreedyActionSelectionStrategy" veya
         * "GibbsSoftMaxActionSelectionStrategy" ise, ilgili tipin nesnesi oluşturulur
         */
        String prototype = attributes.get("prototype");
        if (prototype.equals(GreedyActionSelectionStrategy.class.getCanonicalName())) {
            return new GreedyActionSelectionStrategy();
        } else if (prototype.equals(SoftMaxActionSelectionStrategy.class.getCanonicalName())) {
            return new SoftMaxActionSelectionStrategy();
        } else if (prototype.equals(EpsilonGreedyActionSelectionStrategy.class.getCanonicalName())) {
            return new EpsilonGreedyActionSelectionStrategy(attributes);
        } else if (prototype.equals(GibbsSoftMaxActionSelectionStrategy.class.getCanonicalName())) {
            return new GibbsSoftMaxActionSelectionStrategy();
        }

        return null;
    }

    /**
     * @param strategy ActionSelectionStrategy sınıfından bir nesnedir. serialize metodu, bu stratejinin yapılandırma bilgisini dizeleştirmek için kullanılır.
     * @return String
     * "ActionSelectionStrategy" nesnesini serileştirmek için bir statik metod tanımlar.
     * Metod, "getAttributes" metodunu kullanarak stratejinin özelliklerini alır.
     * "getPrototype" metodunu kullanarak stratejinin prototipini alır.
     * Daha sonra, özellikler ve prototip bir harita içinde saklanır.
     * Bu harita, anahtar-değer çiftleri olarak özellikleri içermektedir.
     * Bu haritadan alınan özellikler, bir dizgiye serileştirilir ve dizgi "anahtar=değer;anahtar=değer" şeklinde döndürülür.
     */
    public static String serialize(ActionSelectionStrategy strategy) {
        Map<String, String> attributes = strategy.getAttributes();
        attributes.put("prototype", strategy.getPrototype());

        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, String> entry : attributes.entrySet()) {
            if (first) {
                first = false;
            } else {
                sb.append(";");
            }
            sb.append(entry.getKey() + "=" + entry.getValue());
        }
        return sb.toString();
    }
}
