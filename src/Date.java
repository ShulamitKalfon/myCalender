import java.io.Serializable;
import java.util.Objects;

/**
 * Serializable value class representing a calendar date (day, month, and year).
 * Overrides {@link #equals(Object)} and {@link #hashCode()} by value so instances
 * can be reliably used as keys in a {@link java.util.HashMap}.
 */
public class Date implements Serializable {
	// Day of the month (1..31)
	private int day;
	// Month of the year (1..12)
	private int month;
	// Four-digit calendar year
	private int year;
	
	/**
	 * Constructs a {@code Date} with the specified day, month, and year.
	 *
	 * @param day   the day of the month
	 * @param month the month of the year
	 * @param year  the calendar year
	 */
	public Date(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}

	/**
	 * Returns the day of the month.
	 *
	 * @return the day value
	 */
	public int getDay() {
		return day;
	}

	/**
	 * Sets the day of the month.
	 *
	 * @param day the new day value
	 */
	public void setDay(int day) {
		this.day = day;
	}

	/**
	 * Returns the month of the year.
	 *
	 * @return the month value
	 */
	public int getMonth() {
		return month;
	}

	/**
	 * Sets the month of the year.
	 *
	 * @param month the new month value
	 */
	public void setMonth(int month) {
		this.month = month;
	}

	/**
	 * Returns the calendar year.
	 *
	 * @return the year value
	 */
	public int getYear() {
		return year;
	}

	/**
	 * Sets the calendar year.
	 *
	 * @param year the new year value
	 */
	public void setYear(int year) {
		this.year = year;
	}

	/**
	 * Computes a hash code based on day, month, and year so equal dates
	 * map to the same bucket in hash-based collections.
	 *
	 * @return the hash code for this date
	 */
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(day), Integer.valueOf(month), Integer.valueOf(year));
	}

	/**
	 * Compares this date to another object for equality based on day, month, and year.
	 *
	 * @param obj the object to compare against
	 * @return {@code true} if {@code obj} is a {@code Date} with matching day, month, and year;
	 *         {@code false} otherwise
	 */
	@Override
	public boolean equals(Object obj) {
		// Same reference in memory
		if (this == obj)
			return true;
		// Null cannot be equal to a non-null Date
		if (obj == null)
			return false;
		// Ensure exact runtime class match
		if (getClass() != obj.getClass())
			return false;
		Date other = (Date) obj;
		// Compare all three date components by value
		return day == other.day && month == other.month && year == other.year;
	}
	
}