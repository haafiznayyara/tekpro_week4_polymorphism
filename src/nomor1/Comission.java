/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor1;

/**
 *
 * @author HAAFIZ
 */
public class Comission extends Hourly {
    private double totalSales;
    private double comissionRate;
    
    public Comission(String eName, String eAddress, String ePhone, String socSecNumber, double rate, double comissionRate){
        super(eName, eAddress, ePhone, socSecNumber, rate);
        this.comissionRate = comissionRate;
        this.totalSales = 0;
    }
    
    public void addSales(double totalSales){
        this.totalSales += totalSales;
    }
    
    public double pay(){
        double payment = super.pay() + (totalSales * comissionRate);
        totalSales = 0;
        return payment;
    }
    
    public String toString(){
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        
        return result;
    }
}
