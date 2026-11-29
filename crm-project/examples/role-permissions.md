# Illustrative authorization design

This matrix is a proposed sample policy, not a security audit of the private application.

| Operation | Owner | Technician | Call center |
| --- | --- | --- | --- |
| Create minimal job | Yes | No | Yes |
| View customer and visit details | All jobs | Assigned jobs only | Scheduling scope |
| Add visit notes and equipment details | All jobs | Assigned jobs only | No |
| Assign or reschedule visit | Yes | No | Yes, within scheduling scope |
| View customer-facing estimate/invoice | Yes | Assigned jobs, approved fields | No |
| View internal part cost | Yes | Assigned jobs, if policy permits | No |
| View payroll or business financial report | Yes | No | No |
| Manage users or permissions | Yes | No | No |

## Server-side decision outline

1. Authenticate the actor and load trusted role membership.
2. Load the requested job and check resource-level access.
3. Check the specific operation; deny unlisted operations by default.
4. Accept only fields that the actor may modify.
5. Apply the change and append an audit entry in one transaction.
6. Build a response containing only fields the actor may read.

Never trust a role, technician ID, invoice total, or assignment supplied by the client as authorization. Hiding a button is a usability measure, not an access check. Assignment changes must take effect on the next server request.
