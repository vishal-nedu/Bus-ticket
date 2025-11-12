package com;

public class Bus 
{
	String bus_id;
	String bus_name;
	String company_name;
	String source;
	String destination;
	String departure_time;
	String arrival_time;
	String duration;
	int seats_availability;
	String ticket_price;
	String features;
	String trip_id;
	public String getTrip_id() {
		return trip_id;
	}
	public void setTrip_id(String trip_id) {
		this.trip_id = trip_id;
	}
	public String getBus_id() {
		return bus_id;
	}
	public void setBus_id(String bus_id) {
		this.bus_id = bus_id;
	}
	public String getBus_name() {
		return bus_name;
	}
	public void setBus_name(String bus_name) {
		this.bus_name = bus_name;
	}
	public String getCompany_name() {
		return company_name;
	}
	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getDeparture_time() {
		return departure_time;
	}
	public void setDeparture_time(String departure_time) {
		this.departure_time = departure_time;
	}
	public String getArrival_time() {
		return arrival_time;
	}
	public void setArrival_time(String arrival_time) {
		this.arrival_time = arrival_time;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public int getSeats_availability() {
		return seats_availability;
	}
	public void setSeats_availability(int seats_availability) {
		this.seats_availability = seats_availability;
	}
	public String getTicket_price() {
		return ticket_price;
	}
	public void setTicket_price(String ticket_price) {
		this.ticket_price = ticket_price;
	}
	public String getFeatures() {
		return features;
	}
	public void setFeatures(String features) {
		this.features = features;
	}
	@Override
	public String toString() {
		return "Bus [bus_id=" + bus_id + ", bus_name=" + bus_name + ", company_name=" + company_name + ", source="
				+ source + ", destination=" + destination + ", departure_time=" + departure_time + ", arrival_time="
				+ arrival_time + ", duration=" + duration + ", seats_availability=" + seats_availability
				+ ", ticket_price=" + ticket_price + ", features=" + features + "]";
	}
	

	

}
