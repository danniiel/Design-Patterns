package templateMethod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserReport extends GeneratorReport {

    private List<User> users = new ArrayList<>();
    private Map<String, List<User>> usersByCity;


    @Override
    protected void extractData() {
        users.addAll(Arrays.asList(new User("daniel", "medellin", true),
                                   new User("karen", "bello", false),
                                   new User("serena", "bello", true)));
        for (User u: users){
            if (u.isActive()){
                System.out.println("📊 [Usuarios] activos" + u.getName() + " usurios extraídos");
            }
        }

    }

    @Override
    protected void processData() {
        // SOLO procesa y guarda — no imprime
        usersByCity = users.stream()
                .collect(Collectors.groupingBy(User::getCity));
        System.out.println("📊 [Usuarios] Agrupados en " +
                                   usersByCity.size() + " ciudades");
    }

    @Override
    protected void generateReport() {
        // SOLO imprime el resultado procesado
        System.out.println("📊 [Reporte Usuarios por Ciudad]");
        usersByCity.forEach((city, list) ->
                                          System.out.println("  " + city + ": " + list.size() + " usuario(s)")
        );
    }
}
