/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package co.unicauca.microkernel.plugins.argentina;

import co.unicauca.microkernel.common.entities.Delivery;
import co.unicauca.microkernel.common.entities.Product;
import co.unicauca.microkernel.common.interfaces.IDeliveryPlugin;

/**
 *
 * @author User
 */
public class ArgentinaDeliveryPlugin implements IDeliveryPlugin {

    @Override
    public double calculateCost(Delivery delivery) {

        Product product = delivery.getProduct();
       

        double cost;

        // El peso del producto determina el costo.
        if (product.getWeight() <= 2) {
            cost = 3;
        } else {
            // El peso adicional después de 2 kg se cobra a 0.8 por kilo.
            cost = 3 + (product.getWeight() - 2) * 0.8;
        }

        return cost;
        
    }


}
