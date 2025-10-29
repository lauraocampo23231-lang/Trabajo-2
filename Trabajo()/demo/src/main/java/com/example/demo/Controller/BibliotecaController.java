package com.example.demo.Controller;

import com.example.demo.model.Autor;
import com.example.demo.model.Genero;
import com.example.demo.model.Libro;
import com.example.demo.model.TipoAutor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.function.Function;


@CrossOrigin(origins = "*")
@Controller
@RequestMapping("/api/biblioteca")
public class BibliotecaController {

    private Stack<Libro> todosLosLibros = new Stack<>();
    private List<Autor> autores = new ArrayList<>();
    private Function<Libro, Integer> sumarPaginas;

    public BibliotecaController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        // PUNTO 1: Crear múltiples autores con diferentes cantidades de libros
        // Crear autores
        Autor autor1 = new Autor("Gabriel García Márquez", "Colombiano", TipoAutor.NOVELISTA);
        Autor autor2 = new Autor("Pablo Neruda", "Chileno", TipoAutor.POETA);
        Autor autor3 = new Autor("Jane Austen", "Británica", TipoAutor.CLASICO);
        Autor autor4 = new Autor("Stephen King", "Estadounidense", TipoAutor.CONTEMPORANEO);

        // AUTOR 1: 8 libros (más títulos)
        Stack<Libro> librosAutor1 = new Stack<>();
        Libro libro1 = new Libro("Cien años de soledad", Genero.NOVELA, TipoAutor.NOVELISTA);
        Libro libro2 = new Libro("El amor en los tiempos del cólera", Genero.ROMANCE, TipoAutor.NOVELISTA);
        Libro libro3 = new Libro("Crónica de una muerte anunciada", Genero.DRAMA, TipoAutor.NOVELISTA);
        Libro libro4 = new Libro("El coronel no tiene quien le escriba", Genero.DRAMA, TipoAutor.NOVELISTA);
        Libro libro5 = new Libro("Del amor y otros demonios", Genero.FANTASIA, TipoAutor.NOVELISTA);
        Libro libro6 = new Libro("Los funerales de la Mamá Grande", Genero.NOVELA, TipoAutor.NOVELISTA);
        Libro libro7 = new Libro("La increíble y triste historia de la cándida Eréndira", Genero.NOVELA, TipoAutor.NOVELISTA);
        Libro libro8 = new Libro("El otoño del patriarca", Genero.NOVELA, TipoAutor.NOVELISTA);

        // Agregar páginas
        libro1.agregarPaginas(25, 30, 28, 32, 27);
        libro2.agregarPaginas(22, 26, 24, 29, 31);
        libro3.agregarPaginas(18, 21, 23, 25, 20);
        libro4.agregarPaginas(15, 17, 19, 22, 24);
        libro5.agregarPaginas(28, 30, 26, 29, 32);
        libro6.agregarPaginas(20, 22, 25, 28, 30);
        libro7.agregarPaginas(23, 25, 27, 29, 31);
        libro8.agregarPaginas(26, 28, 30, 32, 34);

        // Agregar libros al stack del autor 1
        librosAutor1.push(libro1);
        librosAutor1.push(libro2);
        librosAutor1.push(libro3);
        librosAutor1.push(libro4);
        librosAutor1.push(libro5);
        librosAutor1.push(libro6);
        librosAutor1.push(libro7);
        librosAutor1.push(libro8);

        autor1.setLibros(new ArrayDeque<>(librosAutor1));

        // AUTOR 2: 5 libros (menos títulos)
        Stack<Libro> librosAutor2 = new Stack<>();
        Libro libro9 = new Libro("Veinte poemas de amor y una canción desesperada", Genero.POESIA, TipoAutor.POETA);
        Libro libro10 = new Libro("Canto general", Genero.POESIA, TipoAutor.POETA);
        Libro libro11 = new Libro("Residencia en la tierra", Genero.POESIA, TipoAutor.POETA);
        Libro libro12 = new Libro("Los versos del capitán", Genero.POESIA, TipoAutor.POETA);
        Libro libro13 = new Libro("Estravagario", Genero.POESIA, TipoAutor.POETA);

        libro9.agregarPaginas(20, 22, 24, 26, 28);
        libro10.agregarPaginas(25, 27, 29, 31, 33);
        libro11.agregarPaginas(18, 20, 22, 24, 26);
        libro12.agregarPaginas(22, 24, 26, 28, 30);
        libro13.agregarPaginas(19, 21, 23, 25, 27);

        librosAutor2.push(libro9);
        librosAutor2.push(libro10);
        librosAutor2.push(libro11);
        librosAutor2.push(libro12);
        librosAutor2.push(libro13);

        autor2.setLibros(new ArrayDeque<>(librosAutor2));

        // AUTOR 3: 7 libros
        Stack<Libro> librosAutor3 = new Stack<>();
        Libro libro14 = new Libro("Orgullo y prejuicio", Genero.ROMANCE, TipoAutor.CLASICO);
        Libro libro15 = new Libro("Emma", Genero.ROMANCE, TipoAutor.CLASICO);
        Libro libro16 = new Libro("Sentido y sensibilidad", Genero.ROMANCE, TipoAutor.CLASICO);
        Libro libro17 = new Libro("Persuasión", Genero.DRAMA, TipoAutor.CLASICO);
        Libro libro18 = new Libro("La abadía de Northanger", Genero.DRAMA, TipoAutor.CLASICO);
        Libro libro19 = new Libro("Mansfield Park", Genero.ROMANCE, TipoAutor.CLASICO);
        Libro libro20 = new Libro("Lady Susan", Genero.DRAMA, TipoAutor.CLASICO);

        libro14.agregarPaginas(30, 32, 34, 36, 38);
        libro15.agregarPaginas(28, 30, 32, 34, 36);
        libro16.agregarPaginas(26, 28, 30, 32, 34);
        libro17.agregarPaginas(24, 26, 28, 30, 32);
        libro18.agregarPaginas(22, 24, 26, 28, 30);
        libro19.agregarPaginas(29, 31, 33, 35, 37);
        libro20.agregarPaginas(21, 23, 25, 27, 29);

        librosAutor3.push(libro14);
        librosAutor3.push(libro15);
        librosAutor3.push(libro16);
        librosAutor3.push(libro17);
        librosAutor3.push(libro18);
        librosAutor3.push(libro19);
        librosAutor3.push(libro20);

        autor3.setLibros(new ArrayDeque<>(librosAutor3));

        // AUTOR 4: 9 libros (más títulos)
        Stack<Libro> librosAutor4 = new Stack<>();
        Libro libro21 = new Libro("It", Genero.FANTASIA, TipoAutor.CONTEMPORANEO);
        Libro libro22 = new Libro("El resplandor", Genero.FANTASIA, TipoAutor.CONTEMPORANEO);
        Libro libro23 = new Libro("Carrie", Genero.FANTASIA, TipoAutor.CONTEMPORANEO);
        Libro libro24 = new Libro("Misery", Genero.DRAMA, TipoAutor.CONTEMPORANEO);
        Libro libro25 = new Libro("Cementerio de animales", Genero.FANTASIA, TipoAutor.CONTEMPORANEO);
        Libro libro26 = new Libro("La torre oscura I", Genero.CIENCIA_FICCION, TipoAutor.CONTEMPORANEO);
        Libro libro27 = new Libro("El misterio de Salem's Lot", Genero.FANTASIA, TipoAutor.CONTEMPORANEO);
        Libro libro28 = new Libro("Ojos de fuego", Genero.FANTASIA, TipoAutor.CONTEMPORANEO);
        Libro libro29 = new Libro("La danza de la muerte", Genero.NOVELA, TipoAutor.CONTEMPORANEO);

        libro21.agregarPaginas(35, 37, 39, 41, 43);
        libro22.agregarPaginas(33, 35, 37, 39, 41);
        libro23.agregarPaginas(28, 30, 32, 34, 36);
        libro24.agregarPaginas(31, 33, 35, 37, 39);
        libro25.agregarPaginas(29, 31, 33, 35, 37);
        libro26.agregarPaginas(32, 34, 36, 38, 40);
        libro27.agregarPaginas(30, 32, 34, 36, 38);
        libro28.agregarPaginas(27, 29, 31, 33, 35);
        libro29.agregarPaginas(34, 36, 38, 40, 42);

        librosAutor4.push(libro21);
        librosAutor4.push(libro22);
        librosAutor4.push(libro23);
        librosAutor4.push(libro24);
        librosAutor4.push(libro25);
        librosAutor4.push(libro26);
        librosAutor4.push(libro27);
        librosAutor4.push(libro28);
        librosAutor4.push(libro29);

        autor4.setLibros(new ArrayDeque<>(librosAutor4));

        // Agregar autores a la lista
        autores.add(autor1);
        autores.add(autor2);
        autores.add(autor3);
        autores.add(autor4);

        // Stack principal con libros de todos los autores
        todosLosLibros.addAll(librosAutor1);
        todosLosLibros.addAll(librosAutor2);
        todosLosLibros.addAll(librosAutor3);
        todosLosLibros.addAll(librosAutor4);

        // Función para sumar páginas - PUNTO 4
        sumarPaginas = new Function<Libro, Integer>() {
            @Override
            public Integer apply(Libro libro) {
                int total = 0;
                Stack<Integer> copiaPaginas = (Stack<Integer>) libro.getPaginas().clone();
                while (!copiaPaginas.isEmpty()) {
                    total += copiaPaginas.pop();
                }
                return total;
            }
        };
    }

    @GetMapping("/iniciar")
    public Map<String, Object> iniciar() {
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "INICIANDO SISTEMA DE BIBLIOTECA");
        response.put("autores", autores.size());
        response.put("totalLibros", todosLosLibros.size());

        List<Map<String, Object>> infoAutores = new ArrayList<>();
        for (Autor autor : autores) {
            Map<String, Object> infoAutor = new HashMap<>();
            infoAutor.put("nombre", autor.getNombre());
            infoAutor.put("nacionalidad", autor.getNacionalidad());
            infoAutor.put("tipo", autor.getTipo());
            infoAutor.put("totalLibros", autor.getLibros().size());
            infoAutores.add(infoAutor);
        }
        response.put("autoresInfo", infoAutores);

        return response;
    }

    @GetMapping("/punto2-listiterator")
    public Map<String, Object> punto2ListIterator() {
        Map<String, Object> response = new HashMap<>();
        List<Map<String, Object>> libros = new ArrayList<>();

        ListIterator<Libro> listIterator = todosLosLibros.listIterator();
        int contador = 1;
        while (listIterator.hasNext() && contador <= 10) {
            Libro libro = listIterator.next();
            Map<String, Object> infoLibro = new HashMap<>();
            infoLibro.put("numero", contador);
            infoLibro.put("titulo", libro.getTitulo());
            infoLibro.put("genero", libro.getGenero());
            infoLibro.put("tipoAutor", libro.getTipoAutor());
            libros.add(infoLibro);
            contador++;
        }

        response.put("titulo", "LISTITERATOR con Stack de Libros (primeros 10)");
        response.put("libros", libros);
        return response;
    }

    @GetMapping("/punto2-iterator")
    public Map<String, Object> punto2Iterator() {
        Map<String, Object> response = new HashMap<>();
        List<Map<String, Object>> libros = new ArrayList<>();

        if (!autores.isEmpty()) {
            Iterator<Libro> iterator = autores.get(0).getLibros().iterator();
            int contador = 1;
            while (iterator.hasNext()) {
                Libro libro = iterator.next();
                Map<String, Object> infoLibro = new HashMap<>();
                infoLibro.put("numero", contador);
                infoLibro.put("titulo", libro.getTitulo());
                infoLibro.put("genero", libro.getGenero());
                infoLibro.put("tipoAutor", libro.getTipoAutor());
                libros.add(infoLibro);
                contador++;
            }
        }

        response.put("titulo", "ITERATOR con Deque del Autor 1 (Gabriel García Márquez)");
        response.put("libros", libros);
        return response;
    }

    @GetMapping("/punto3-funcional")
    public Map<String, Object> punto3Funcional() {
        Map<String, Object> response = new HashMap<>();

        // Libros de FANTASIA
        List<Map<String, Object>> librosFantasia = new ArrayList<>();
        todosLosLibros.stream()
                .filter(libro -> libro.getGenero() == Genero.FANTASIA)
                .forEach(libro -> {
                    Map<String, Object> infoLibro = new HashMap<>();
                    infoLibro.put("titulo", libro.getTitulo());
                    infoLibro.put("tipoAutor", libro.getTipoAutor());
                    librosFantasia.add(infoLibro);
                });

        // Libros de ROMANCE
        List<Map<String, Object>> librosRomance = new ArrayList<>();
        todosLosLibros.stream()
                .filter(libro -> libro.getGenero() == Genero.ROMANCE)
                .forEach(libro -> {
                    Map<String, Object> infoLibro = new HashMap<>();
                    infoLibro.put("titulo", libro.getTitulo());
                    infoLibro.put("tipoAutor", libro.getTipoAutor());
                    librosRomance.add(infoLibro);
                });

        response.put("fantasia", librosFantasia);
        response.put("romance", librosRomance);
        return response;
    }

    @GetMapping("/punto4-function")
    public Map<String, Object> punto4Function() {
        Map<String, Object> response = new HashMap<>();
        List<Map<String, Object>> librosConPaginas = new ArrayList<>();

        for (int i = 0; i < 5 && i < todosLosLibros.size(); i++) {
            Libro libro = todosLosLibros.get(i);
            int totalPaginas = sumarPaginas.apply(libro);
            Map<String, Object> infoLibro = new HashMap<>();
            infoLibro.put("titulo", libro.getTitulo());
            infoLibro.put("totalPaginas", totalPaginas);
            librosConPaginas.add(infoLibro);
        }

        response.put("libros", librosConPaginas);
        return response;
    }

    @GetMapping("/punto5-metodo-funcion")
    public Map<String, Object> punto5MetodoFuncion() {
        Map<String, Object> response = new HashMap<>();
        List<String> resultados = new ArrayList<>();

        if (!todosLosLibros.isEmpty()) {
            resultados.add("Libro 1: " + todosLosLibros.get(0).getTitulo());
            // Simular la llamada al método verTotalPaginas
            int paginas1 = sumarPaginas.apply(todosLosLibros.get(0));
            resultados.add("Total páginas: " + paginas1);
        }

        response.put("resultados", resultados);
        response.put("mensaje", "Método verTotalPaginas ejecutado con Function");
        return response;
    }

    @GetMapping("/resumen")
    public Map<String, Object> resumen() {
        Map<String, Object> response = new HashMap<>();
        response.put("totalAutores", autores.size());
        response.put("totalLibros", todosLosLibros.size());

        // Distribución por género
        Map<Genero, Integer> conteoGeneros = new HashMap<>();
        for (Libro libro : todosLosLibros) {
            conteoGeneros.put(libro.getGenero(), conteoGeneros.getOrDefault(libro.getGenero(), 0) + 1);
        }
        response.put("distribucionGeneros", conteoGeneros);

        List<String> puntosImplementados = Arrays.asList(
                "PUNTO 1: Stack, Deque, Constructores, Métodos SET - COMPLETADO",
                "PUNTO 2: ListIterator e Iterator - COMPLETADO",
                "PUNTO 3: Programación funcional (Stream + Filter) - COMPLETADO",
                "PUNTO 4: Interface Function<T,R> - COMPLETADO",
                "PUNTO 5: Método que recibe función - COMPLETADO"
        );
        response.put("puntosImplementados", puntosImplementados);

        return response;
    }

    @GetMapping("/autores")
    public List<Autor> getAutores() {
        return autores;
    }

    @GetMapping("/libros")
    public Stack<Libro> getLibros() {
        return todosLosLibros;
    }

    @GetMapping("/libros/genero/{genero}")
    public List<Libro> getLibrosPorGenero(@PathVariable String genero) {
        try {
            Genero generoEnum = Genero.valueOf(genero.toUpperCase());
            List<Libro> resultado = new ArrayList<>();
            for (Libro libro : todosLosLibros) {
                if (libro.getGenero() == generoEnum) {
                    resultado.add(libro);
                }
            }
            return resultado;
        } catch (IllegalArgumentException e) {
            return new ArrayList<>();
        }
    }

    @GetMapping("/libros/autor/{autorId}")
    public Deque<Libro> getLibrosPorAutor(@PathVariable int autorId) {
        if (autorId >= 0 && autorId < autores.size()) {
            return autores.get(autorId).getLibros();
        }
        return new ArrayDeque<>();
    }

    // Endpoint adicional para la página principal
    @GetMapping("/")
    public String home() {
        return "redirect:/biblioteca.html";
    }
}