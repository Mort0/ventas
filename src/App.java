import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        
        System.out.println("Venta de Productos!");

        Proveedor proveedor_temu = new Proveedor(
            1, 
            "Temu", 
            "Tienda de productos Chinos", 
            "China");

        Proveedor proveedor_shein = new Proveedor(
                1,
                "Shein",
                "Tienda de productos Chinos",
                "China");

        ArrayList<Producto> stock = new ArrayList<>();
        stock.add(new Producto(1,"TV LG","Televisor de 50P",500,10,proveedor_temu));
        stock.add(new Producto(2,"Nevera Haceb","Nevera Haceb de 19 libras",230,5,proveedor_temu));
        stock.add(new Producto(3,"Macbook air M4","Macbook air M4 de 13P",899,10,proveedor_temu));
        stock.add(new Producto(4,"Blusa gucci","Blusa gucci talla xs",120,8,proveedor_shein));
        stock.add(new Producto(5,"Waka Nova","Waka Nova 16k puffs 5%",79,20,proveedor_shein));

        ArrayList<Cliente> clientes = new ArrayList<>();
        clientes.add(new Cliente(1,"109166374","Cedula","Carlos Andres","Martinez","31099283847","carlosandres@gmail.com"));
        clientes.add(new Cliente(2,"109112364","Cedula","Felipe","Mirt","30439283847","mirtfe@gmail.com"));
        clientes.add(new Cliente(3,"109188938","Pasaporte","Mario","Cardenas","322988495","cardenast@gmail.com"));
        clientes.add(new Cliente(4,"20453438","Cedula extranjera","Yaper","Diotodo","34923721","ysela@creyo.com"));
        clientes.add(new Cliente(5,"1004560432","Cedula","Armando","Paredes","3012345678","armandopardes@gmail.com"));

        Vendedor vendedor_1 = new Vendedor(
            2,
            "109166374",
            "Cedula",
            "Juan",
            "Perez",
            "3109928384",
            "juanperez@gmail.com",
            "Auxiliar",
            "V001"
        );
        Vendedor vendedor_2 = new Vendedor(
                1,
                "109166375",
                "Cedula",
                "Felipe",
                "Perez",
                "3109123387",
                "felperez@gmail.com",
                "Gerente",
                "V002"
        );

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("VENDEDOR: "+vendedor_1.getVendedorCompleto()+"\n"+"++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("VENDEDOR: "+vendedor_2.getVendedorCompleto()+"\n"+"++++++++++++++++++++++++++++++++++++++++++++++++");

        System.out.println("Stock inicial: ");
        for(int p = 0; p < 5; p++){
            System.out.println(" -"+stock.get(p).getNombre()+": "+stock.get(p).getStock());
        }

        ArrayList<Venta> venta = new ArrayList<>();
        venta.add(new Venta(clientes.get(0), stock.get(0), vendedor_1, LocalDate.of(2026, Month.AUGUST, 12), "Efectivo", 2));
        stock.get(0).setStock(stock.get(0).getStock() - 2);
        venta.add(new Venta(clientes.get(1), stock.get(1), vendedor_1, LocalDate.of(2026, Month.FEBRUARY, 24), "Tarjeta", 3));
        stock.get(1).setStock(stock.get(1).getStock() - 3);
        venta.add(new Venta(clientes.get(2), stock.get(2), vendedor_1, LocalDate.of(2026, Month.JUNE, 1), "Bono", 5));
        stock.get(2).setStock(stock.get(2).getStock() - 5);
        venta.add(new Venta(clientes.get(3), stock.get(3), vendedor_2, LocalDate.of(2026, Month.MAY, 14), "Efectivo", 8));
        stock.get(3).setStock(stock.get(3).getStock() - 8);
        venta.add(new Venta(clientes.get(4), stock.get(4), vendedor_2, LocalDate.of(2026, Month.AUGUST, 1), "Tarjeta", 20));
        stock.get(4).setStock(stock.get(4).getStock() - 20);


        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");

        System.out.println("Stock final: ");
        for(int p = 0; p < 5; p++){
            System.out.println(" -"+stock.get(p).getNombre()+": "+stock.get(p).getStock());
        }

        System.out.println("************************************************\nVentas entre Enero y Junio: "+"\n__________________");
        LocalDate inicio = LocalDate.of(2026, 1, 1);
        LocalDate fin = LocalDate.of(2026, 6, 30);

        System.out.println(getPeriodo(inicio, fin, venta));

        }

    public static String getPeriodo(LocalDate inicio, LocalDate fin, ArrayList<Venta> venta){ 
        String resultado = "";
        for (Venta v : venta) {
            if (!v.getFecha().isBefore(inicio) && !v.getFecha().isAfter(fin)) {
                resultado += v.getCliente().getNombre()+"\n"
                        +v.getProducto().getNombre()+": "
                        +v.getCantidad()+"\n"
                        +v.getFecha()+"\n__________________\n";
            }
        }
        return resultado;
        }

    }